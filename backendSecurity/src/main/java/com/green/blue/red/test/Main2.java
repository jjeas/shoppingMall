package com.green.blue.red.test;

import lombok.extern.slf4j.Slf4j;

import java.util.*;

@Slf4j
public class Main2 {

    public static void main(String[] args) {

        Integer[] arr = {3,13,23,50};

        List<Map<String,Integer>> listOfMap = Arrays.stream(arr).map(i->{
            if(i==50) {
                return Map.of("A",i, "B",i*2, "C",i*3, "D",i*4);
            }
            else {
                return Map.of("A",i, "B",i+2, "C",i+4, "D",i+6);
            }}).toList();

        log.info("result:{}",listOfMap);
    }
}
