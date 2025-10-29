package com.green.blue.red.test;

import lombok.extern.slf4j.Slf4j;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

@Slf4j
public class MapTest2 {

    public static ScoreVO changeName(String name){
        return ScoreVO.builder()
                .sname(name)
                .build();
    }

    public static void main(String[] args) {
        Map<String,ScoreVO> map = new HashMap<>();
        String[][] str = {
                {"a1","b1","c1"},
                {"이재오","홍길동","권기현"}
        };
        for (int j = 0; j < 3; j++) {
                map.put(str[0][j],changeName(str[1][j]));
        }

        Map<String,ScoreVO> scoreVOMap = IntStream.rangeClosed(0,2).boxed()
                .collect(Collectors.toMap(i->str[0][i],
                        i->changeName(str[1][i])));

        log.info("{}",map);
        log.info("{}",scoreVOMap);

        String gugu ="";
        for (int i = 2; i < 10; i++) {
            for (int j = 1; j < 10; j++) {
                gugu += i + "x" + j + "=" + i*j + "\n";
            }
            gugu += "==========================\n";
        }
        System.out.println(gugu);
    }
}
