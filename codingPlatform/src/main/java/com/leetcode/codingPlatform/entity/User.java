package com.leetcode.codingPlatform.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.util.List;
@Entity
@Data
public class User {

    @Id
    @GeneratedValue
    private Long userId;
    private String username;
    private String details;
    public User(Long userId, String username, String details) {
        this.userId = userId;
        this.username = username;
        this.details = details;
    }
    @OneToMany(mappedBy = "user",cascade = CascadeType.ALL)
    private List<Submission> submissions;
    @OneToMany(mappedBy = "author",cascade = CascadeType.ALL)
    private List<Discussion> discussions;

    public User() {

    }
}