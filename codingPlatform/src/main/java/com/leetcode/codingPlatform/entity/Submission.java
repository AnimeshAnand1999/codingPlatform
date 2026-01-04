package com.leetcode.codingPlatform.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Submission{
    @ManyToOne
    @JoinColumn(name="problem_id")
    private Problem problem;
    @ManyToOne
    @JoinColumn(name="user_id")
    private User user;
    @Id
    @GeneratedValue
    private Long submissionId;
    private String body;
    private Status status;
    public Submission(Problem problem, User user, Long submissionId, String body, Status status){
        this.problem = problem;
        this.user = user;
        this.submissionId = submissionId;
        this.body = body;
        this.status = status;
    }

    public Submission() {

    }
}