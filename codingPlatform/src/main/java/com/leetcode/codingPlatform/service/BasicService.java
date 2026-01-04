package com.leetcode.codingPlatform.service;

import com.leetcode.codingPlatform.dto.EditorialDto;
import com.leetcode.codingPlatform.dto.ProblemDto;
import com.leetcode.codingPlatform.dto.SubmissionDto;
import com.leetcode.codingPlatform.dto.UserDto;
import com.leetcode.codingPlatform.entity.Editorial;
import com.leetcode.codingPlatform.entity.Problem;
import com.leetcode.codingPlatform.entity.Submission;
import com.leetcode.codingPlatform.entity.User;
import com.leetcode.codingPlatform.repository.EditorialRepo;
import com.leetcode.codingPlatform.repository.ProblemRepo;
import com.leetcode.codingPlatform.repository.SubmissionRepo;
import com.leetcode.codingPlatform.repository.UserRepo;
import org.springframework.http.converter.json.ProblemDetailJacksonMixin;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class BasicService {
    private final ProblemRepo problemRepo;
    private final EditorialRepo editorialRepo;
    private final SubmissionRepo submissionRepo;
    private final UserRepo userRepo;

    public BasicService(ProblemRepo problemRepo, EditorialRepo editorialRepo, SubmissionRepo submissionRepo, UserRepo userRepo) {
        this.problemRepo = problemRepo;
        this.editorialRepo = editorialRepo;
        this.submissionRepo = submissionRepo;
        this.userRepo = userRepo;
    }
    public List<ProblemDto> getAllProblems() {
         List<Problem> ls =  problemRepo.findAll();
         List<ProblemDto> problemDtos = new ArrayList<>();
         for(com.leetcode.codingPlatform.entity.Problem p : ls){
            ProblemDto problemDto = new ProblemDto();
            problemDto.setId(p.getId());
            problemDto.setTitle(p.getTitle());
            problemDto.setDescription(p.getDescription());
            problemDto.setDifficulty(p.getDifficulty());
            problemDtos.add(problemDto);
         }
         return problemDtos;
    }

    public List<ProblemDto> getProblemsInRange(Long start, Long end) {

        return problemRepo.findAll().stream().filter(x -> x.getId() >= start && x.getId() <= end).map(x -> {
            ProblemDto problemDto = new ProblemDto();
            problemDto.setId(x.getId());
            problemDto.setTitle(x.getTitle());
            problemDto.setDescription(x.getDescription());
            problemDto.setDifficulty(x.getDifficulty());
            return problemDto;
        }).collect(Collectors.toList());
    }

    public ProblemDto createProblem(ProblemDto problemDto) {
        Problem problem = new Problem();
        problem.setTitle(problemDto.getTitle());
        problem.setDescription(problemDto.getDescription());
        problem.setDifficulty(problemDto.getDifficulty());
        Problem savedProblem = problemRepo.save(problem);
        ProblemDto savedProblemDto = new ProblemDto();
        savedProblemDto.setId(savedProblem.getId());
        savedProblemDto.setTitle(savedProblem.getTitle());
        savedProblemDto.setDescription(savedProblem.getDescription());
        savedProblemDto.setDifficulty(savedProblem.getDifficulty());
        return savedProblemDto;
    }

    public EditorialDto createEditorial(EditorialDto editorialDto) {
        Editorial editorial = new Editorial();
        editorial.setContent(editorialDto.getContent());
        Problem problem = problemRepo.findById(editorialDto.getProblemId()).orElseThrow();
        editorial.setProblem(problem);
        Editorial savedEditorial = editorialRepo.save(editorial);
        EditorialDto savedEditorialDto = new EditorialDto();
        savedEditorialDto.setId(editorial.getId());
        savedEditorialDto.setContent(editorial.getContent());
        savedEditorialDto.setProblemId(problem.getId());
        return savedEditorialDto;
    }

    public List<EditorialDto> getAllEditorials() {
        List<Editorial> ls =  editorialRepo.findAll();
        List<EditorialDto> editorialDtos = new ArrayList<>();
        for(Editorial e : ls){
           EditorialDto editorialDto = new EditorialDto();
           editorialDto.setId(e.getId());
           editorialDto.setContent(e.getContent());
           editorialDto.setProblemId(e.getProblem().getId());
           editorialDtos.add(editorialDto);
        }
        return editorialDtos;
    }

    public EditorialDto getEditorialById(Long id) {
        Editorial e = editorialRepo.findById(id).orElseThrow();
        EditorialDto editorialDto = new EditorialDto();
        editorialDto.setId(e.getId());
        editorialDto.setContent(e.getContent());
        editorialDto.setProblemId(e.getProblem().getId());
        return editorialDto;
    }

    public SubmissionDto createSubmission(SubmissionDto submissionDto) {
        Submission submission = new Submission();
        submission.setProblem(problemRepo.findById(submissionDto.getProblemId()).orElseThrow());
        submission.setUser(userRepo.findById(submissionDto.getUserId()).orElseThrow());
        submission.setSubmissionId(submissionDto.getSubmissionId());
        submission.setBody(submissionDto.getBody());
        Submission savedSubmission = submissionRepo.save(submission);
        SubmissionDto savedSubmissionDto = new SubmissionDto();
        savedSubmissionDto.setSubmissionId(savedSubmission.getSubmissionId());
        savedSubmissionDto.setProblemId(savedSubmission.getProblem().getId());
        savedSubmissionDto.setUserId(savedSubmission.getUser().getUserId());
        savedSubmissionDto.setBody(savedSubmission.getBody());
        return savedSubmissionDto;
    }

    public List<SubmissionDto> getSubmissionsByProblemId(Long problemId) {
        List<Submission> ls = submissionRepo.findByProblemId(problemId);
        List<SubmissionDto> submissionDtos = new ArrayList<>();
        for(Submission s : ls){
           SubmissionDto submissionDto = new SubmissionDto();
           submissionDto.setSubmissionId(s.getSubmissionId());
           submissionDto.setProblemId(s.getProblem().getId());
           submissionDto.setUserId(s.getUser().getUserId());
           submissionDto.setBody(s.getBody());
           submissionDtos.add(submissionDto);
        }
        return submissionDtos;
    }

    public UserDto createUser(UserDto userDto) {

        User user = new User();
        user.setUsername(userDto.getUsername());
        user.setDetails(userDto.getDetails());
        User savedUser = userRepo.save(user);
        UserDto savedUserDto = new UserDto();
        savedUserDto.setUserId(savedUser.getUserId());
        savedUserDto.setUsername(savedUser.getUsername());
        savedUserDto.setDetails(savedUser.getDetails());
        return savedUserDto;
    }

    public UserDto getUserById(Long userId) {
        User u = userRepo.findById(userId).orElseThrow();
        UserDto userDto = new UserDto();
        userDto.setUserId(u.getUserId());
        userDto.setUsername(u.getUsername());
        userDto.setDetails(u.getDetails());
        return userDto;
    }
}
