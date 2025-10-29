package com.green.blue.red.test;

import lombok.extern.slf4j.Slf4j;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Slf4j
public class Test {

    public static void main(String[] args){
        List<Star> list = new ArrayList<>();
        list.add(new Star(1,60,70));

        Star star = Optional.of(list.get(0)).filter(i->i.getNo()==3).orElseGet(()->{
             Star s =  Star.builder()
                    .no(3)
                    .eng(90)
                    .math(30)
                    .build();
             list.add(s);
             return s;
        });
        log.info("star:{}",list);
    }
}
