package com.leetcode.codingPlatform.dto;

import lombok.Data;

@Data
public class EditorialDto {
    private Long problemId;
    private Long id;
    private String content;
    public EditorialDto(Long problemId, Long id, String content){
        this.problemId = problemId;
        this.id = id;
        this.content = content;
    }

    public EditorialDto() {

    }
}
