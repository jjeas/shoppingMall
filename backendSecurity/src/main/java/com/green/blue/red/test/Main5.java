package com.green.blue.red.test;

import lombok.extern.slf4j.Slf4j;

import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

@Slf4j
public class Main5 {
    static Map<String,String> v(String[][] str){
        String a ="";
        int b =0;
        String c ="";
        int d =0;
        for(String[] i : str){
                a += i[0].substring(0,i[0].length()-1);
                b += Integer.parseInt(i[0].substring(i[0].length()-1));
                c += i[1].substring(0,i[1].length()-1);
                d += Integer.parseInt(i[1].substring(i[1].length()-1));
            }
        return Map.of("a_1",a,"a_2",String.valueOf(b),"a_3",c,"a_4",String.valueOf(d));
    }
    public static void main(String[] args) {
      String[][] str = {
              {"사랑5","믿음7"},
              {"증오9","필승3"},
              {"별2","기현8"},
      };

      Map<String,String> result = v(str);
        System.out.println(result);

    }
}
