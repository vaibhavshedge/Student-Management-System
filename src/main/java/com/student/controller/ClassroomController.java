package com.student.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.student.entity.Classroom;
import com.student.entity.ClassroomType;
import com.student.response.APIResponse;
import com.student.service.ClassroomService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/classrooms")
public class ClassroomController {

    @Autowired
    private ClassroomService classroomService;

    @PostMapping
    public ResponseEntity<APIResponse<Classroom>> saveClassroom(@RequestBody @Valid Classroom classroom) {

        return new ResponseEntity<>(
                new APIResponse<>(HttpStatus.CREATED.value(),
                        "Classroom Saved Successfully",
                        classroomService.saveClassroom(classroom)),
                HttpStatus.CREATED);
    }

    @GetMapping("/{classroomNo}")
    public ResponseEntity<APIResponse<Classroom>> getClassroomById(@PathVariable int classroomNo) {

        return ResponseEntity.ok(
                new APIResponse<>(HttpStatus.OK.value(),
                        "Classroom Found",
                        classroomService.getClassroomById(classroomNo)));
    }

    @GetMapping
    public ResponseEntity<APIResponse<List<Classroom>>> getAllClassrooms() {

        return ResponseEntity.ok(
                new APIResponse<>(HttpStatus.OK.value(),
                        "Classrooms Retrieved Successfully",
                        classroomService.getAllClassrooms()));
    }

    @PutMapping("/{classroomNo}")
    public ResponseEntity<APIResponse<Classroom>> updateClassroom(
            @PathVariable int classroomNo,
            @RequestBody @Valid Classroom classroom) {

        return ResponseEntity.ok(
                new APIResponse<>(HttpStatus.OK.value(),
                        "Classroom Updated Successfully",
                        classroomService.updateClassroom(classroomNo, classroom)));
    }

    @DeleteMapping("/{classroomNo}")
    public ResponseEntity<APIResponse<String>> deleteClassroom(@PathVariable int classroomNo) {

        return ResponseEntity.ok(
                new APIResponse<>(HttpStatus.OK.value(),
                        classroomService.deleteClassroom(classroomNo),
                        null));
    }

    @GetMapping("/type/{classroomType}")
    public ResponseEntity<APIResponse<List<Classroom>>> getClassroomsByType(
            @PathVariable ClassroomType classroomType) {

        return ResponseEntity.ok(
                new APIResponse<>(HttpStatus.OK.value(),
                        "Classrooms Retrieved Successfully",
                        classroomService.getClassroomsByType(classroomType)));
    }
}