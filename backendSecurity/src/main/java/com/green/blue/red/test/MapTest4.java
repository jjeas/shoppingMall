package com.green.blue.red.test;

import lombok.extern.slf4j.Slf4j;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

@Slf4j
public class MapTest4 {

    public static void main(String[] args) {
        Map<String, List<Integer>> map = new HashMap<>();
        String[] str = {"a","b","c"};
        for (int i = 0; i < 3; i++) {
            List<Integer> list = new ArrayList<>();
            list.add(1+(i*2));
            map.put(str[i],list);
        }
        log.info("map:{}",map);

        Map<String, List<Integer>> map2 = new HashMap<>();
        Integer[] integers = {1,2,5};
        for (int i = 0; i < 3; i++) {
            List<Integer> list = new ArrayList<>();
            for (int j = 1; j < 6; j++) {
                list.add(integers[i]*j);
            }
            map2.put(str[i],list);
        }
        log.info("map2:{}",map2);

        Map<String, List<Integer>> map3 = IntStream.rangeClosed(0,2).boxed().collect(Collectors.toMap(i->str[i],
                i-> IntStream.rangeClosed(1,5).boxed().map(j->integers[i]*j).toList()
                ));
        log.info("map3:{}",map3);

    }
}
