package com.leetcode.codingPlatform.dto;

import jdk.jfr.DataAmount;
import lombok.Data;

@Data
public class ProblemDto {
    private Long id;
    private String title;
    private String description;
    private String difficulty;
}
