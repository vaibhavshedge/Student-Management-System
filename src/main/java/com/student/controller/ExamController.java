package com.student.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.student.entity.Exam;
import com.student.entity.ExamType;
import com.student.response.APIResponse;
import com.student.service.ExamService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/exams")
public class ExamController {

    @Autowired
    private ExamService examService;

    @PostMapping
    public ResponseEntity<APIResponse<Exam>> saveExam(@RequestBody @Valid Exam exam) {

        return new ResponseEntity<>(
                new APIResponse<>(HttpStatus.CREATED.value(),
                        "Exam Saved Successfully",
                        examService.saveExam(exam)),
                HttpStatus.CREATED);
    }

    @GetMapping("/{examId}")
    public ResponseEntity<APIResponse<Exam>> getExamById(@PathVariable int examId) {

        return ResponseEntity.ok(
                new APIResponse<>(HttpStatus.OK.value(),
                        "Exam Found",
                        examService.getExamById(examId)));
    }

    @GetMapping
    public ResponseEntity<APIResponse<List<Exam>>> getAllExams() {

        return ResponseEntity.ok(
                new APIResponse<>(HttpStatus.OK.value(),
                        "Exams Retrieved Successfully",
                        examService.getAllExams()));
    }

    @PutMapping("/{examId}")
    public ResponseEntity<APIResponse<Exam>> updateExam(
            @PathVariable int examId,
            @RequestBody @Valid Exam exam) {

        return ResponseEntity.ok(
                new APIResponse<>(HttpStatus.OK.value(),
                        "Exam Updated Successfully",
                        examService.updateExam(examId, exam)));
    }

    @DeleteMapping("/{examId}")
    public ResponseEntity<APIResponse<String>> deleteExam(@PathVariable int examId) {

        return ResponseEntity.ok(
                new APIResponse<>(HttpStatus.OK.value(),
                        examService.deleteExam(examId),
                        null));
    }

    @GetMapping("/type/{examType}")
    public ResponseEntity<APIResponse<List<Exam>>> getExamsByType(
            @PathVariable ExamType examType) {

        return ResponseEntity.ok(
                new APIResponse<>(HttpStatus.OK.value(),
                        "Exams Retrieved Successfully",
                        examService.getExamsByType(examType)));
    }
}