package com.student.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import com.student.entity.College;
import com.student.response.APIResponse;
import com.student.service.CollegeService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/colleges")
public class CollegeController {

    @Autowired
    private CollegeService collegeService;

    @PostMapping
    public ResponseEntity<APIResponse<College>> saveCollege(@RequestBody @Valid College college) {

        return new ResponseEntity<>(
                new APIResponse<>(201, "College Saved Successfully", collegeService.saveCollege(college)),
                HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<APIResponse<College>> getCollegeById(@PathVariable int id) {

        return ResponseEntity.ok(
                new APIResponse<>(200, "College Found", collegeService.getCollegeById(id)));
    }

    @GetMapping
    public ResponseEntity<APIResponse<List<College>>> getAllColleges() {

        return ResponseEntity.ok(
                new APIResponse<>(200, "Colleges Retrieved Successfully", collegeService.getAllColleges()));
    }

    @PutMapping("/{id}")
    public ResponseEntity<APIResponse<College>> updateCollege(@PathVariable int id,
            @RequestBody @Valid College college) {

        return ResponseEntity.ok(
                new APIResponse<>(200, "College Updated Successfully", collegeService.updateCollege(id, college)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<APIResponse<String>> deleteCollege(@PathVariable int id) {

        return ResponseEntity.ok(
                new APIResponse<>(200, collegeService.deleteCollege(id), null));
    }

    @GetMapping("/email/{email}")
    public ResponseEntity<APIResponse<College>> getCollegeByEmail(@PathVariable String email) {

        return ResponseEntity.ok(
                new APIResponse<>(200, "College Found", collegeService.getCollegeByEmail(email)));
    }
}