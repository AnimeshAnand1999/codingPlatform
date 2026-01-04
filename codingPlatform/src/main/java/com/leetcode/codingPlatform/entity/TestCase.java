package com.leetcode.codingPlatform.entity;

import jakarta.persistence.*;

@Entity
public class TestCase {
    @Id
    @GeneratedValue
    Long id;
    String input;
    String expectedOutput;
    @ManyToOne
    @JoinColumn(name = "problem_id")
    Problem problem;
}
