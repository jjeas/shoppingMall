package com.green.blue.red.test;

import lombok.extern.slf4j.Slf4j;

import java.util.Map;

@Slf4j
public class Main3 {
    public static void main(String[] args) {
        String[] data = {"홍길동3","김말자9","김개똥이다8","권기현이다6","지렁이3"};
        String str = "";
        int s=0;
        for(String i : data){
            str += i.substring(0, i.length()-1);
            s += Integer.parseInt(i.substring(i.length()-1));
        };
         Map<String,String> result = Map.of("문자열결합", str, "더하기", String.valueOf(s));
         log.info("결과:{}",result);
    }
}
