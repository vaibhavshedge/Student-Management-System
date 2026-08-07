package com.student.service;

import java.util.List;

import com.student.entity.Exam;
import com.student.entity.ExamType;

public interface ExamService {

    Exam saveExam(Exam exam);

    Exam getExamById(int examId);

    List<Exam> getAllExams();

    Exam updateExam(int examId, Exam exam);

    String deleteExam(int examId);

    List<Exam> getExamsByType(ExamType examType);
}