package com.student.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.student.response.APIResponse;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(StudentNotFoundException.class)
    public ResponseEntity<APIResponse<String>> handleStudentNotFound(StudentNotFoundException e) {

        APIResponse<String> response = new APIResponse<>(
                HttpStatus.NOT_FOUND.value(),
                e.getMessage(),
                null);

        return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(TeacherNotFoundException.class)
    public ResponseEntity<APIResponse<String>> handleTeacherNotFound(TeacherNotFoundException e) {

        APIResponse<String> response = new APIResponse<>(
                HttpStatus.NOT_FOUND.value(),
                e.getMessage(),
                null);

        return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(SubjectNotFoundException.class)
    public ResponseEntity<APIResponse<String>> handleSubjectNotFound(SubjectNotFoundException e) {

        APIResponse<String> response = new APIResponse<>(
                HttpStatus.NOT_FOUND.value(),
                e.getMessage(),
                null);

        return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(CollegeNotFoundException.class)
    public ResponseEntity<APIResponse<String>> handleCollegeNotFound(CollegeNotFoundException e) {

        APIResponse<String> response = new APIResponse<>(
                HttpStatus.NOT_FOUND.value(),
                e.getMessage(),
                null);

        return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(AdminNotFoundException.class)
    public ResponseEntity<APIResponse<String>> handleAdminNotFound(AdminNotFoundException e) {

        APIResponse<String> response = new APIResponse<>(
                HttpStatus.NOT_FOUND.value(),
                e.getMessage(),
                null);

        return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(AccountNotFoundException.class)
    public ResponseEntity<APIResponse<String>> handleAccountNotFound(AccountNotFoundException e) {

        APIResponse<String> response = new APIResponse<>(
                HttpStatus.NOT_FOUND.value(),
                e.getMessage(),
                null);

        return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(ClassroomNotFoundException.class)
    public ResponseEntity<APIResponse<String>> handleClassroomNotFound(ClassroomNotFoundException e) {

        APIResponse<String> response = new APIResponse<>(
                HttpStatus.NOT_FOUND.value(),
                e.getMessage(),
                null);

        return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(ExamNotFoundException.class)
    public ResponseEntity<APIResponse<String>> handleExamNotFound(ExamNotFoundException e) {

        APIResponse<String> response = new APIResponse<>(
                HttpStatus.NOT_FOUND.value(),
                e.getMessage(),
                null);

        return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
    }
    
    @ExceptionHandler(Exception.class)
    public ResponseEntity<APIResponse<String>> handleAllRemaining(Exception e) {

        APIResponse<String> response = new APIResponse<>(
                HttpStatus.NOT_FOUND.value(),
                e.getMessage(),
                null);

        return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
    }
}