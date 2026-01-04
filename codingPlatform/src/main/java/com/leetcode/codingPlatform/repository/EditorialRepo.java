package com.leetcode.codingPlatform.repository;

import com.leetcode.codingPlatform.entity.Editorial;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EditorialRepo extends JpaRepository<Editorial,Long> {
}
