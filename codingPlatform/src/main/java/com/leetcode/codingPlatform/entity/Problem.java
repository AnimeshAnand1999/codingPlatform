package com.leetcode.codingPlatform.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Entity
@Data
public class Problem{
    @Id
    @GeneratedValue
    Long id;
    String title;
    String description;
    String difficulty;
    @OneToMany(mappedBy = "problem", cascade =  CascadeType.ALL)
    private List<Submission> submissions;
    @OneToMany(mappedBy = "problem", cascade = CascadeType.ALL)
    private List<Discussion> discussions;
    @OneToMany(mappedBy = "problem", cascade = CascadeType.ALL)
    private List<TestCase> testCases;
    public Problem(Long id, String title, String description, String difficulty){
        this.id = id;
        this.title = title;
        this.description = description;
        this.difficulty = difficulty;
    }

    public Problem() {

    }
}