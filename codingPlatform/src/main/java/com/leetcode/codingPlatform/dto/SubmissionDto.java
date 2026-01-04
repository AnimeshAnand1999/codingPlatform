package com.leetcode.codingPlatform.dto;

import lombok.Data;

@Data
public class SubmissionDto {
    private Long submissionId;
    private Long userId;
    private Long problemId;
    private String body;
    private String status;
}
