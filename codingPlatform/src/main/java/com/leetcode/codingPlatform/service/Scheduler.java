package com.leetcode.codingPlatform.service;

import com.leetcode.codingPlatform.entity.Submission;
import com.leetcode.codingPlatform.entity.TestCase;
import com.leetcode.codingPlatform.repository.SubmissionRepo;
import com.leetcode.codingPlatform.utility.PlatformCompiler;
import org.springframework.scheduling.annotation.Scheduled;

import java.util.List;

import static com.leetcode.codingPlatform.entity.Status.ACCEPTED;
import static com.leetcode.codingPlatform.entity.Status.REJECTED;

public class Scheduler {

    SubmissionRepo submissionRepo;
    PlatformCompiler platformCompiler;
    public Scheduler(SubmissionRepo submissionRepo, PlatformCompiler platformCompiler) {
        this.platformCompiler = platformCompiler;
        this.submissionRepo = submissionRepo;
    }
    @Scheduled(fixedDelay = 2000)
    public void pickPendingSubmissions() {
        List<Submission> pendingSubmissions = fetchPendingSubmissionsFromDB();
        for(Submission submission : pendingSubmissions) {
            List<TestCase> testCases = submission.getProblem().getTestCases();
            Boolean allPassed = true;
            for(TestCase testCase : testCases) {
                allPassed = platformCompiler.compileAndRun(submission, testCase);
                if(!allPassed) {
                    break;
                }
            }
            System.out.println("Processing submission ID: " + submission.getSubmissionId());
            // Update submission status after processing
            if(allPassed) {
                submission.setStatus(ACCEPTED);
            } else {
                submission.setStatus(REJECTED);
            }
            submissionRepo.save(submission);
        }
    }

    private List<Submission> fetchPendingSubmissionsFromDB() {
        return submissionRepo.findTop10ByStatus("PENDING");
    }
}
