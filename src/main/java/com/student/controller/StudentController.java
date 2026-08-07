package com.student.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.student.entity.PresentYear;
import com.student.entity.Student;
import com.student.response.APIResponse;
import com.student.service.StudentService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/students")
public class StudentController {

    @Autowired
    private StudentService studentService;

    @PostMapping
    public ResponseEntity<APIResponse<Student>> saveStudent(@RequestBody @Valid Student student){

        Student savedStudent = studentService.saveStudent(student);

        APIResponse<Student> response = new APIResponse<>(
                HttpStatus.CREATED.value(),
                "Student Saved Successfully",
                savedStudent);

        return new ResponseEntity<>(response,HttpStatus.CREATED);
    }

    @GetMapping("/{studentId}")
    public ResponseEntity<APIResponse<Student>> getStudentById(@PathVariable int studentId){

        Student student = studentService.getStudentById(studentId);

        APIResponse<Student> response = new APIResponse<>(
                HttpStatus.OK.value(),
                "Student Found",
                student);

        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<APIResponse<List<Student>>> getAllStudents(){

        List<Student> students = studentService.getAllStudents();

        APIResponse<List<Student>> response = new APIResponse<>(
                HttpStatus.OK.value(),
                "Students Retrieved Successfully",
                students);

        return ResponseEntity.ok(response);
    }

    @PutMapping("/{studentId}")
    public ResponseEntity<APIResponse<Student>> updateStudent(
            @PathVariable int studentId,
            @RequestBody @Valid Student student){

        Student updatedStudent = studentService.updateStudent(studentId, student);

        APIResponse<Student> response = new APIResponse<>(
                HttpStatus.OK.value(),
                "Student Updated Successfully",
                updatedStudent);

        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{studentId}")
    public ResponseEntity<APIResponse<String>> deleteStudent(@PathVariable int studentId){

        String message = studentService.deleteStudent(studentId);

        APIResponse<String> response = new APIResponse<>(
                HttpStatus.OK.value(),
                message,
                null);

        return ResponseEntity.ok(response);
    }

    @GetMapping("/email/{email}")
    public ResponseEntity<APIResponse<Student>> getStudentByEmail(@PathVariable String email){

        Student student = studentService.getStudentByEmail(email);

        APIResponse<Student> response = new APIResponse<>(
                HttpStatus.OK.value(),
                "Student Found",
                student);

        return ResponseEntity.ok(response);
    }

    @GetMapping("/year/{presentYear}")
    public ResponseEntity<APIResponse<List<Student>>> getStudentsByYear(
            @PathVariable PresentYear presentYear){

        List<Student> students = studentService.getStudentsByPresentYear(presentYear);

        APIResponse<List<Student>> response = new APIResponse<>(
                HttpStatus.OK.value(),
                "Students Retrieved Successfully",
                students);

        return ResponseEntity.ok(response);
    }
}