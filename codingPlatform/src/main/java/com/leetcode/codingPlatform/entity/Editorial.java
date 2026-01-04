package com.leetcode.codingPlatform.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Editorial{
    @OneToOne
    @JoinColumn(name = "problem_id")
    private Problem problem;
    @Id
    @GeneratedValue
    private Long id;
    private String content;
    public Editorial(Problem problem, long id, String content){
        this.problem = problem;
        this.id = id;
        this.content = content;
    }

    public Editorial() {

    }
}