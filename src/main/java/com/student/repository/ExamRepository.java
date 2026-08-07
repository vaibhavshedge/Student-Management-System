package com.student.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.student.entity.Exam;
import com.student.entity.ExamType;

public interface ExamRepository extends JpaRepository<Exam, Integer> {

    List<Exam> findByExamType(ExamType examType);

}