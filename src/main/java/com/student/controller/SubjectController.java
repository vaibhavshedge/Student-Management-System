package com.student.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import com.student.entity.Subject;
import com.student.response.APIResponse;
import com.student.service.SubjectService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/subjects")
public class SubjectController {

    @Autowired
    private SubjectService subjectService;

    @PostMapping
    public ResponseEntity<APIResponse<Subject>> saveSubject(@RequestBody @Valid Subject subject) {

        return new ResponseEntity<>(
                new APIResponse<>(201, "Subject Saved Successfully", subjectService.saveSubject(subject)),
                HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<APIResponse<Subject>> getSubjectById(@PathVariable int id) {

        return ResponseEntity.ok(
                new APIResponse<>(200, "Subject Found", subjectService.getSubjectById(id)));
    }

    @GetMapping
    public ResponseEntity<APIResponse<List<Subject>>> getAllSubjects() {

        return ResponseEntity.ok(
                new APIResponse<>(200, "Subjects Retrieved Successfully", subjectService.getAllSubjects()));
    }

    @PutMapping("/{id}")
    public ResponseEntity<APIResponse<Subject>> updateSubject(@PathVariable int id,
            @RequestBody @Valid Subject subject) {

        return ResponseEntity.ok(
                new APIResponse<>(200, "Subject Updated Successfully", subjectService.updateSubject(id, subject)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<APIResponse<String>> deleteSubject(@PathVariable int id) {

        return ResponseEntity.ok(
                new APIResponse<>(200, subjectService.deleteSubject(id), null));
    }

    @GetMapping("/name/{name}")
    public ResponseEntity<APIResponse<Subject>> getSubjectByName(@PathVariable String name) {

        return ResponseEntity.ok(
                new APIResponse<>(200, "Subject Found", subjectService.getSubjectByName(name)));
    }
}