package com.green.blue.red.controller;

import com.green.blue.red.dto.CartItemDTO;
import com.green.blue.red.dto.CartItemListDTO;
import com.green.blue.red.service.CartService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RestController
@RequiredArgsConstructor
@Slf4j
@RequestMapping("/api/cart")
public class CartController {

    private final CartService service;

    @PreAuthorize("hasAnyRole('USER')")
//    @PreAuthorize("#itemDTO.email == authentication.name")
    @PostMapping("/change")
    public List<CartItemListDTO> changeCart(@RequestBody CartItemDTO dto){
        log.info("{}",dto);
        if(dto.getQty() <= 0) {
            return service.remove(dto.getCino());
        }
        return service.addOrModify(dto);
    }

    @PreAuthorize("hasAnyRole('USER')")
    @GetMapping("/items")
    public List<CartItemListDTO> getCartItems(Principal principal) {
        log.info("-------장바구니 -------------------------------------");
        String email = principal.getName();
        log.info("--------------------------------------------");
        log.info("email:{}",email);

        return service.getCartItems(email);

    }

    @PreAuthorize("hasAnyRole('ROLE_USER')")
    @DeleteMapping("/{cino}")
    public List<CartItemListDTO> removeFromCart(@PathVariable("cino") Long cino){
        log.info("cart item no:{}", cino);
        return service.remove(cino);
    }

}