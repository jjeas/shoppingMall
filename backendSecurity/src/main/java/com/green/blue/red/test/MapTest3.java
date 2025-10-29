package com.green.blue.red.test;

import lombok.extern.slf4j.Slf4j;

import java.util.HashMap;
import java.util.Map;

@Slf4j
public class MapTest3 {

    public static void main(String[] args) {
        Map<Integer,Long> map = new HashMap<>();
        int a=7;

        for (int i = 1; i < 5; i++) {
            map.put(i,i*5L);
            a+=(i*2)+1;
        }
        log.info("a:{}, map:{}",a,map);
    }
}
