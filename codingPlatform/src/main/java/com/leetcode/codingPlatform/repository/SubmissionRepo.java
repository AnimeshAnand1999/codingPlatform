package com.leetcode.codingPlatform.repository;

import com.leetcode.codingPlatform.entity.Submission;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SubmissionRepo extends JpaRepository<Submission,Long> {
    List<Submission> findByProblemId(Long problemId);

    List<Submission> findByStatus(String pending);

    List<Submission> findTop10ByStatus(String pending);
}
