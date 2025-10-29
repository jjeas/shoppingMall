package com.green.blue.red.util;


import ch.qos.logback.core.testUtil.RandomUtil;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import net.coobird.thumbnailator.Thumbnails;

@Component
@Slf4j
//@RequiredArgsConstructor

public class CustomFileUtil {

    @Value("${com.green.blue.red.upload}")
    private String uploadPath;

    @PostConstruct
    public void init() {
        File tempFolder = new File(uploadPath);
        if(tempFolder.exists()==false) tempFolder.mkdirs(); // 폴더가 존재하지 않으면 폴더를 생성
        uploadPath = tempFolder.getAbsolutePath();

        log.info("-------------- 폴더 생성 ----------------");
        log.info(uploadPath);
    }

    public List<String> saveFiles(List<MultipartFile> files) throws RuntimeException{
        if(files == null || files.size()==0) return null; // controller로 부터 파일을 추가하지 않을 경우

        List<String> uploadNames = new ArrayList<>();
        for(MultipartFile i : files) {
            // UUID는 고유아이디를 생성해주는 자바 utility, 파일명이 동일할 경우 처리
            String saveNamed = UUID.randomUUID().toString()+"_"+i.getOriginalFilename();
            log.info("여기는 {}",saveNamed);
            Path savePath = Paths.get(uploadPath.trim(),saveNamed.trim());
            try{
                Files.copy(i.getInputStream(),savePath);

                // 썸내일 관련 추가
                String contentType = i.getContentType();
                if(contentType != null && contentType.startsWith("image")) {
                    Path thumbnailPath = Paths.get(uploadPath.trim(),"s_"+saveNamed.trim());

                    Thumbnails.of(savePath.toFile())
                            .size(200,200)
                            .toFile(thumbnailPath.toFile());
                }
                uploadNames.add(saveNamed);
            } catch (IOException e) {
                throw new RuntimeException(e.getMessage());
            }
        }
        return uploadNames;
        // 일반적으로는 file server가 있고, 그 파일 서버와 경로를 db에서 가지고 있음
        // db는 고가라서 가능한 큰 파일을 저장하지 않음
    }

    // c://a/b/c/a.jpg => separator하면, a.jpg만 찾는 것
    public ResponseEntity<Resource> getFile(String fileName) {
        Resource resource = new FileSystemResource(uploadPath+File.separator+fileName);
        if(!resource.exists()) resource = new FileSystemResource(uploadPath+File.separator+fileName);
        HttpHeaders headers = new HttpHeaders();

        try {
            String check = Files.probeContentType(resource.getFile().toPath());
            headers.add("Content-Type",check);

            headers.add("ContentType",check);

        } catch(Exception e) {
            return ResponseEntity.internalServerError().build();
        }
        return ResponseEntity.ok().headers(headers).body(resource);
    }
    public void deleteFils(List<String> fileNames){
        if(fileNames==null || fileNames.size()==0) return;
        fileNames.forEach(i->{
            //썸네일이 있는지 확인하고 삭제
            String thumbnailFileName ="s_" +i;
            Path thumbnailPath =Paths.get(uploadPath,thumbnailFileName);
            Path filePath =Paths.get(uploadPath,i);
            try{
                Files.deleteIfExists(filePath);
                Files.deleteIfExists(thumbnailPath);
            }catch (IOException e){
                throw new RuntimeException(e.getMessage());
            }
        });
    }


}
