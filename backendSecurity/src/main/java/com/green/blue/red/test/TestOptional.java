package com.green.blue.red.test;

import lombok.extern.slf4j.Slf4j;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@Slf4j
public class TestOptional {
    public static void main(String[] args){
        String name1 = Optional.ofNullable("loose").orElse("test");
        log.info("name1:{}",name1);

        String name2 = Optional.of("").filter(i->!i.isBlank()).orElseGet(()->"test");
        log.info("name2:{}",name2);

        String name3 = Optional.of("권기현").filter(i->!(i.length()%3==0)).orElseGet(()->"3의 배수가 아입니다");
        log.info("name2:{}",name3);

        List<String> strList = Arrays.asList(
                "Kwonkihyun","JeonByeol","Johyungwoo","KimYura","ShinSora","ImByeongGuk","Parkjongmin","Kangminseok","Jeonjaeseok","LeeGunHo","Nashinyoung"
        );

        for (int i = 0; i < strList.size(); i++) {
            String str = Optional.of(strList.get(i)).filter(j->j.startsWith("K")).orElseGet(()->"첫글자가 K가 아입니다.");
            log.info("str:{}",str);
        }

        strList.stream().map(i->Optional.of(i).filter(j->j.startsWith("K")).orElseGet(()->"첫글자가 K가 아인교.")).forEach(System.out::println);

        strList.stream().map(i->i.substring(0,1)).map(j->Optional.of(j).filter(k->k.equals("K")).orElseGet(()->"첫글자가 K가 아니다")).forEach(System.out::println);
    }
}
