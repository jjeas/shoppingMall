package com.green.blue.red.repository;

import com.green.blue.red.domain.Todo;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

import java.lang.reflect.Array;
import java.time.LocalDate;
import java.util.*;
import java.util.stream.LongStream;

@SpringBootTest
@Slf4j
public class TodoRepositoryTests {
    @Autowired
    private TodoRepository r;
    boolean[] rr={true,false};
    @Test
    public void insertDummy(){
        //200개 추가
        List<Todo> list = LongStream.rangeClosed(1, 200).mapToObj(i -> new Todo(
                null,
                "제목" + i,
                "작성자" + i,
                rr[(int) (Math.random() * rr.length)],
                LocalDate.of(2020, (int)(1+(1+i)%11), (int) (1+i%27))
        )).toList();
        list.forEach(i->r.save(i));
    }
    @Test
    public void testRead(){
        //문제를 풀어요
        //findAll로 모든id로 검색을 하여 짝수인 id 홀수인 id를 분류하여
        Map<String,List<Todo>> map =new HashMap<>();
        map.put("홀수",new ArrayList<>());
        map.put("짝수",new ArrayList<>());
        //findById로 검색하여
//        {"홀수":[],"짝수":[]}
        r.findAll().forEach(i->{
                    if(i.getTno()%2==0) map.get("짝수").add(i);
                    else map.get("홀수").add(i);
            Optional<Todo> v = r.findById(i.getTno());
            System.out.println("이것은  findById를 공부하기위함 =>"+v.get());
        });
        System.out.println(map);
    }
    @Test
    public void testModify(){
        Long tno =33l;
        Optional<Todo> result= r.findById(tno);
        Todo todo= result.orElseThrow();
        todo.changeTitle("33번이 수정되었어요");
        todo.changeComplete(true);
        todo.changeDueDate(LocalDate.of(2025,9,30));
        r.save(todo);
    }
    // 문1)  전체 데이터를  tno값을 title의 문자열을 읽은 값에 앞에 추가하여 저장
    // 예를 들어  "감사합니다" 였으면 "3감사합니다"로 수정
    // complete는 ture이면  false로 false이면 true로 수정
    @Test
    public void testModify2(){
        r.findAll().forEach(todo->{
            todo.changeTitle(todo.getTno()+ todo.getTitle());
            todo.changeComplete(!todo.isComplete());
           // todo.changeDueDate(LocalDate.of(2025,9,30));
            r.save(todo);
        });

    }
    @Test
    public void testDelete(){
        Long tno =1l;
        r.deleteById(tno);
    }
    //문 2) findAll을 이용하여  title의 문자열의 길이가 짝수인것만 골라서
    //deleteById를 호출하여 삭제
    @Test
    public void testDelete2(){
        r.findAll().forEach(i->{
            if(i.getTitle().length()%2==0)  r.deleteById(i.getTno());
        });
    }
    @Test
    public void testPaging(){
        Pageable pageable= PageRequest.of(0,10, Sort.by("tno").descending());
        Page<Todo> result = r.findAll(pageable);
        System.out.println(result.getTotalElements());
        result.getContent().stream().forEach(i-> log.info("todo={}",i));
        //총 데이터의 갯수를 찾으시고
        //findAll().size() 데이터의 크기이고 size=10으로 ,20,30,40 으로 해봐서
        // page를 데이터의 크기 만큼 반복해서 출력하세요
        //size 10으로 page=0,1,2,3,4,... findAll().size()/size
        //size 20으로 page=0,1,2,3,4,... findAll().size()/size
        //size 30으로 page=0,1,2,3,4,... findAll().size()/size
        //size 40으로 page=0,1,2,3,4,... findAll().size()/size


    }
    @Test
    public void findaLLPAGE(){
        int dataSize= r.findAll().size();
        for(int j: Arrays.asList(10,20,30,40)){
            for (int i = 0; i < (int)(dataSize/j); i++) {
                Pageable pageable= PageRequest.of(i,j,Sort.by("title").descending());
                Page<Todo> p = r.findAll(pageable);
                log.info("page={}, data={}",i,p);
            }
            System.out.println(j + " 개의 size ==========================");
        }
        //[tno , title, writer ]를 기준으로 page단위로 출력 ,
        // 오름차순 , 내림차순으로 번갈아 출력
    }
    @Test
    public void findaLLPAGE22(){
        int cnt=0;
        int dataSize= r.findAll().size();
        for (int r1 = 0; r1 < 2; r1++) {
            for (String k :Arrays.asList("tno","title","writer")) {

                for(int j: Arrays.asList(10,20,30,40)){
                    log.info(cnt+++ "  r={}, 정렬기순:{}, size={}", r1,k, j);
                    for (int i = 0; i < (int)(dataSize/j); i++) {
                        if(r1%2==0){
                            Pageable pageable= PageRequest.of(i,j,Sort.by(k));
                            Page<Todo> p = r.findAll(pageable);
                            log.info("page={}, data={}",i,p);
                        } else{
                            Pageable pageable= PageRequest.of(i,j,Sort.by(k).descending());
                            Page<Todo> p = r.findAll(pageable);
                            log.info("page={}, data={}",i,p);
                        }
                    }
                    System.out.println(j + " 개의 size ==========================");
                }
            }
        }
    }
}
