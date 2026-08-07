package com.student.service;

import java.util.List;

import com.student.entity.PresentYear;
import com.student.entity.Student;

public interface StudentService {

    Student saveStudent(Student student);

    Student getStudentById(int studentId);

    List<Student> getAllStudents();

    Student updateStudent(int studentId, Student student);

    String deleteStudent(int studentId);

    Student getStudentByEmail(String studentEmail);

    List<Student> getStudentsByPresentYear(PresentYear presentYear);
}