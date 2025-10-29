package com.green.blue.red.service;

import com.green.blue.red.dto.PageRequestDTO;
import com.green.blue.red.dto.PageResponseDTO;
import com.green.blue.red.dto.ProductDTO;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.PageRequest;

@Transactional
public interface ProductService {
    public PageResponseDTO<ProductDTO> getList(PageRequestDTO dto);
    Long register(ProductDTO dto);
    ProductDTO get(Long pno);
    //10월 14일
    void modify(ProductDTO dto);
    void  remove(Long pno);
}
