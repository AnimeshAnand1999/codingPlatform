package com.leetcode.codingPlatform.entity;

import jakarta.persistence.*;

@Entity
public class Discussion{
    @ManyToOne
    @JoinColumn(name="problem_id")
    private Problem problem;
    @ManyToOne
    @JoinColumn(name="author_id")
    private User author;
    @Id
    @GeneratedValue
    private Long DiscussionId;
    private String content;
    Discussion(Problem problem, User author, Long DiscussionId, String content){
        this.problem=problem;
        this.author=author;
        this.DiscussionId=DiscussionId;
        this.content=content;
    }
}