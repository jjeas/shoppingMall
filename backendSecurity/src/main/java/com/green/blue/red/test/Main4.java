package com.green.blue.red.test;

import lombok.extern.slf4j.Slf4j;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

@Slf4j
public class Main4 {
    public static void main(String[] args) {
      String[][] str = {
              {""+11,"23","197","210"},
              {""+21,"33","117","210"},
              {""+19,"73","127","212"},
              {""+14,"63","172","213"},
              {""+111,"13","117","214"},
              {""+1,"3","5","7"},
      };
      int[] sum = new int[str[0].length];
      for(String[] i : str){
          for (int j = 0; j < sum.length; j++) {
              sum[j] += Integer.parseInt(i[j].trim());
          }
      }
      Map<String,Integer> map = Map.of("a_1",sum[0],"a_2",sum[1],"a_3",sum[2],"a_4",sum[3]);
        System.out.println(map);
    }
}
