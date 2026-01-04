package com.leetcode.codingPlatform.repository;

import com.leetcode.codingPlatform.entity.Problem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProblemRepo extends JpaRepository<Problem, Long> {
}
