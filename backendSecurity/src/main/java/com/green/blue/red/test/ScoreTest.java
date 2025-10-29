package com.green.blue.red.test;

import lombok.extern.slf4j.Slf4j;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

@Slf4j
public class ScoreTest {
    public static String calcGrade(float avg) {
        String grade = "";
        if (avg >= 90) grade = "수";
        else if (avg >= 80) grade = "우";
        else if (avg >= 70) grade = "미";
        else if (avg >= 60) grade = "양";
        else grade = "가";
        return grade;
    }

    public static void main(String[] args) {
        String[] name = {"홍길동1", "김길동", "김말자", "권기현", "전별", "김유라", "조형우", "신소라", "임병국"};
        Integer[] korea = {30, 50, 70, 100, 66, 77, 55, 100, 20};
        Integer[] eng = {50, 98, 88, 80, 5, 100, 77, 50, 10};
        Integer[] math = {70, 99, 66, 70, 95, 88, 66, 40, 90};

//        List<ScoreVO> scoreVOList = IntStream.rangeClosed(0, 8).boxed().map(i -> {
//            ScoreVO s = new ScoreVO();
//            s.setSno(((i % 3)+1) + "번");
//            s.setKorea(korea[i]);
//            s.setEng(eng[i]);
//            s.setMath(math[i]);
//            s.setTotal(s.getKorea() + s.getEng() + s.getMath());
//            s.setAvg(s.getTotal() / 3.0f);
//            s.setGrade(calcGrade(s.getAvg()));
//            s.setSname(name[i]);
//            return s;
//        }).toList();
//        log.info("scoreVOList:{}",scoreVOList);

        Map<String, Map<String, ScoreVO>> classMap = IntStream.rangeClosed(0, 2).boxed().collect(Collectors.toMap(
                i -> (i + 1) + "반",
                i -> IntStream.rangeClosed(0, 2).boxed().collect(Collectors.toMap(
                                j -> (j + 1) + "번",
                                j -> {
                                    int cnt = i * 3 + j;
                                    ScoreVO s = new ScoreVO();
                                    s.setSno(((j % 3) + 1) + "번");
                                    s.setKorea(korea[cnt]);
                                    s.setEng(eng[cnt]);
                                    s.setMath(math[cnt]);
                                    s.setTotal(s.getKorea() + s.getEng() + s.getMath());
                                    s.setAvg(s.getTotal() / 3.0f);
                                    s.setGrade(calcGrade(s.getAvg()));
                                    s.setSname(name[cnt]);
                                    return s;
                                }
                        )
                )));

        log.info("result:{}", classMap);


//        Map<String,Map<String,ScoreVO>> resultMap = new HashMap<>();
//        for (int i = 0; i < 3; i++) resultMap.put((i+1)+"반",new HashMap<>());
//        for (int i = 0; i < 9; i++) {
//            if(i<3) resultMap.get("1반").put(scoreVOList.get(i).getSno(),scoreVOList.get(i));
//            else if(i<6) resultMap.get("2반").put(scoreVOList.get(i).getSno(),scoreVOList.get(i));
//            else resultMap.get("3반").put(scoreVOList.get(i).getSno(),scoreVOList.get(i));
//        }
//       log.info("resultMap:{}",resultMap);


    }
}
