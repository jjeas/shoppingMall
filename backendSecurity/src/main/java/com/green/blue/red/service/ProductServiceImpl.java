package com.green.blue.red.service;

import com.green.blue.red.domain.Product;
import com.green.blue.red.domain.ProductImage;
import com.green.blue.red.dto.PageRequestDTO;
import com.green.blue.red.dto.PageResponseDTO;
import com.green.blue.red.dto.ProductDTO;
import com.green.blue.red.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@Slf4j
@RequiredArgsConstructor
@Transactional
public class ProductServiceImpl implements ProductService {

    private final ProductRepository repository;

    @Override
    public PageResponseDTO<ProductDTO> getList(PageRequestDTO dto) {
        log.info("product Service 전체 조회 : {}", dto);
        Pageable pageable = PageRequest.of(dto.getPage() - 1,
                dto.getSize(),
                Sort.by("pno").descending()
        );
        Page<Object[]> result = repository.selectList(pageable);
        List<ProductDTO> dtoList = result.get().map(i -> {
            Product product = (Product) i[0];
            ProductImage productImage = (ProductImage) i[1];
            ProductDTO productDTO = ProductDTO.builder()
                    .pno(product.getPno())
                    .pname(product.getPname())
                    .pdesc(product.getPdesc())
                    .price(product.getPrice())
                    .build();
            String imageStr = productImage.getFileName();
            productDTO.setUploadFileName(List.of(imageStr));
            return productDTO;
        }).toList();
        long totalCount = result.getTotalElements();
        return PageResponseDTO.<ProductDTO>withAll()
                .dtoList(dtoList)
                .totalCount(totalCount)
                .pageRequestDTO(dto)
                .build();
    }

    private Product dtoToEntity(ProductDTO dto) {
        Product product = Product.builder()
                .pno(dto.getPno())
                .pname(dto.getPname())
                .pdesc(dto.getPdesc())
                .price(dto.getPrice())
                .build();
        List<String> uploadFileNames = dto.getUploadFileName();
        if (uploadFileNames == null) return product;
        uploadFileNames.stream().forEach(i -> {
            product.addImageString(i);
        });
        return product;
    }

    @Override
    public Long register(ProductDTO dto) {
        log.info("service 등록 : dto:{}", dto);
        dto.setUploadFileName(List.of(""));
        Product product = dtoToEntity(dto);
        Product result = repository.save(product);
        return result.getPno();
    }

    private ProductDTO entityToDTO(Product product) {
        ProductDTO productDTO = ProductDTO.builder()
                .pno(product.getPno())
                .pname(product.getPname())
                .pdesc(product.getPdesc())
                .price(product.getPrice())
                .build();
        List<ProductImage> imageList = product.getImageList();
        if (imageList == null || imageList.size() == 0) return productDTO;
        List<String> fileNameList = imageList.stream().map(productImage ->
                productImage.getFileName()).toList();
        log.info("fileNameList:{}",fileNameList);
        productDTO.setUploadFileName(fileNameList);
        return productDTO;
    }

    @Override
    public ProductDTO get(Long pno) {
        Optional<Product> result = repository.selectOne(pno);
        Product product = result.orElseThrow();
        return entityToDTO(product);
    }

    @Override
    public void modify(ProductDTO dto) {
        log.info("service 수정 dto: {}",dto);
        Optional<Product> result = repository.findById(dto.getPno());
        Product product = result.orElseThrow();

        product.changeName(dto.getPname());
        product.changeDesc(dto.getPdesc());
        product.changePrice(dto.getPrice());
        product.clearList();
        //이미지 관련
        List<String> uploadFileNames = dto.getUploadFileName();
        if(uploadFileNames!=null && uploadFileNames.size()>0)
            uploadFileNames.forEach(i->product.addImageString(i));
        repository.save(product);
    }

    @Override
    public void remove(Long pno) {
        log.info("service 삭제 pno:{}",pno);
        repository.updateToDelete(pno,true);
    }
}
