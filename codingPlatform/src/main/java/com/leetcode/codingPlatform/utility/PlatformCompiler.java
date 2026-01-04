package com.leetcode.codingPlatform.utility;

import com.leetcode.codingPlatform.entity.Submission;
import com.leetcode.codingPlatform.entity.TestCase;
import org.springframework.stereotype.Component;

@Component
public class PlatformCompiler {


    public Boolean compileAndRun(Submission submission, TestCase testCase) {
        // Mock implementation for compilation and execution
        // In a real-world scenario, this would involve invoking a compiler and running the code in a secure environment
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        if (submission.getBody().contains("ab")) {
            return true; // Simulate passing the test case
        }
        return false; // Simulate failing the test case
    }
}
