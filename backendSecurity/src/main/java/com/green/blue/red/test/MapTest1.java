package com.green.blue.red.test;

import lombok.extern.slf4j.Slf4j;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;

@Slf4j
public class MapTest1 {

    public static void main(String[] args) {
        String[] str = {
                "1","2","3","4","5","6"
        };
        Map<String, Integer> map = new HashMap<>();
        map.put("a1",Integer.parseInt(str[0]));

        for (int i = 0; i < str.length; i++) {
           map.put("a"+((i*2)+1),Integer.parseInt(str[i]));
        }
        log.info("result:{}",map);
    }
}
