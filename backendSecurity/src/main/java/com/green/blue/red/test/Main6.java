package com.green.blue.red.test;

import lombok.extern.slf4j.Slf4j;

import java.util.HashMap;
import java.util.Map;

@Slf4j
public class Main6 {

    public static int numSum(String[] str, int idx){
        return Integer.parseInt(str[idx].substring(str[idx].length()-1));
    }

    public static String strSum(String[] str, int idx){
        String s = "";
        for(int i=0; i<idx; i++){
            s += str[i].substring(0,str[i].length()-1);
        }
        return s;
    }

    public static void main(String[] args) {

        String[][] str = {
                {"사랑5","믿음7"},
                {"증오9","필승3"},
                {"별2","기현8"},
        };


        Map<String, String> map3 = new HashMap<>();

        String st = "";
        for(int i=0; i<4; i++) map3.put("a_"+(i+1), "");
        for(int i=0; i<3; i++) { //객체
            for(int j=0; j<2; j++){//사랑5
                log.info("i={},j={},data={}",i,j,str[i][j]);
                String key = "a_"+(j+1);
                map3.put(key, map3.get(key)+strSum(str[i], j));
            }
        }
        log.info("map3:{}",map3);
    }
}