package com.student.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.student.entity.Teacher;
import com.student.response.APIResponse;
import com.student.service.TeacherService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/teachers")
public class TeacherController {

    @Autowired
    private TeacherService teacherService;

    @PostMapping
    public ResponseEntity<APIResponse<Teacher>> saveTeacher(@RequestBody @Valid Teacher teacher) {

        Teacher savedTeacher = teacherService.saveTeacher(teacher);

        return new ResponseEntity<>(
                new APIResponse<>(HttpStatus.CREATED.value(), "Teacher Saved Successfully", savedTeacher),
                HttpStatus.CREATED);
    }

    @GetMapping("/{teacherId}")
    public ResponseEntity<APIResponse<Teacher>> getTeacherById(@PathVariable int teacherId) {

        return ResponseEntity.ok(new APIResponse<>(HttpStatus.OK.value(),
                "Teacher Found",
                teacherService.getTeacherById(teacherId)));
    }

    @GetMapping
    public ResponseEntity<APIResponse<List<Teacher>>> getAllTeachers() {

        return ResponseEntity.ok(new APIResponse<>(HttpStatus.OK.value(),
                "Teachers Retrieved Successfully",
                teacherService.getAllTeachers()));
    }

    @PutMapping("/{teacherId}")
    public ResponseEntity<APIResponse<Teacher>> updateTeacher(@PathVariable int teacherId,
            @RequestBody @Valid Teacher teacher) {

        return ResponseEntity.ok(new APIResponse<>(HttpStatus.OK.value(),
                "Teacher Updated Successfully",
                teacherService.updateTeacher(teacherId, teacher)));
    }

    @DeleteMapping("/{teacherId}")
    public ResponseEntity<APIResponse<String>> deleteTeacher(@PathVariable int teacherId) {

        return ResponseEntity.ok(new APIResponse<>(HttpStatus.OK.value(),
                teacherService.deleteTeacher(teacherId),
                null));
    }

    @GetMapping("/email/{email}")
    public ResponseEntity<APIResponse<Teacher>> getTeacherByEmail(@PathVariable String email) {

        return ResponseEntity.ok(new APIResponse<>(HttpStatus.OK.value(),
                "Teacher Found",
                teacherService.getTeacherByEmail(email)));
    }

    @GetMapping("/salary/{salary}")
    public ResponseEntity<APIResponse<List<Teacher>>> getTeacherBySalary(@PathVariable double salary) {

        return ResponseEntity.ok(new APIResponse<>(HttpStatus.OK.value(),
                "Teachers Retrieved Successfully",
                teacherService.getTeachersBySalary(salary)));
    }
}