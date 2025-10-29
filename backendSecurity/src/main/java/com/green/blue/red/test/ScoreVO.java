package com.green.blue.red.test;

import jakarta.persistence.Entity;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
@Setter
@ToString
public class ScoreVO {
    private String sno;
    private int korea;
    private int eng;
    private int math;
    private int total;
    private float avg;
    private String grade;
    private String sname;
}
