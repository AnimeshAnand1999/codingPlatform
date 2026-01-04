package com.leetcode.codingPlatform.controller;

import com.leetcode.codingPlatform.dto.EditorialDto;
import com.leetcode.codingPlatform.dto.ProblemDto;
import com.leetcode.codingPlatform.dto.SubmissionDto;
import com.leetcode.codingPlatform.dto.UserDto;
import com.leetcode.codingPlatform.entity.Submission;
import com.leetcode.codingPlatform.service.BasicService;
import org.springframework.beans.factory.parsing.Problem;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class CrudController {

    private final BasicService basicService;

    public CrudController(BasicService basicService) {
        this.basicService = basicService;
    }

    @GetMapping("/hello")
    public String hello() {
        return "Hello, World!";
    }
//
//    @GetMapping("/problems")
//    public List<ProblemDto> getAllProblems() {
//        // Logic to retrieve all problems
//        return basicService.getAllProblems(); // Placeholder return
//    }

    @GetMapping("/problems")
    public List<ProblemDto> getProblems(@RequestParam Long start, @RequestParam Long end){
        return basicService.getProblemsInRange(start, end);
    }

    @PostMapping("/problem")
    public ProblemDto createProblem(@RequestBody ProblemDto problemDto){
        return basicService.createProblem(problemDto);
    }

    @PostMapping("/editorial")
    public EditorialDto createSolution(@RequestBody EditorialDto editorialDto){
        return basicService.createEditorial(editorialDto);
    }
    @GetMapping("/editorials")
    public List<EditorialDto> getAllEditorials() {
        return basicService.getAllEditorials();
    }
    @GetMapping("/editorial/{id}")
    public EditorialDto getEditorialById(@PathVariable Long id) {
        return basicService.getEditorialById(id);
    }

    @PostMapping("/submission")
    public SubmissionDto createSubmission(@RequestBody SubmissionDto submissionDto){
        return basicService.createSubmission(submissionDto);
    }

    @GetMapping("/submissions")
    public List<SubmissionDto> getSubmissionsByProblemId(@RequestParam Long problemId){
        return basicService.getSubmissionsByProblemId(problemId);
    }

    @PostMapping("/user")
    public UserDto createUser(@RequestBody UserDto userDto){
        return basicService.createUser(userDto);
    }

    @GetMapping("/users")
    public UserDto getUserById(@RequestParam Long userId){
        return basicService.getUserById(userId);
    }
}
