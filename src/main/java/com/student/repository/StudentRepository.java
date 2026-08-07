package com.student.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.student.entity.PresentYear;
import com.student.entity.Student;

public interface StudentRepository extends JpaRepository<Student, Integer> {

    Optional<Student> findByStudentEmail(String studentEmail);

    List<Student> findByPresentYear(PresentYear presentYear);

    boolean existsByStudentEmail(String studentEmail);

    @Query("select s from Student s where s.studentAge>=?1")
    List<Student> getStudentsAboveAge(int age);

}