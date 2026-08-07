package com.student.serviceimplementation;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.student.entity.Exam;
import com.student.entity.ExamType;
import com.student.exception.ExamNotFoundException;
import com.student.repository.ExamRepository;
import com.student.service.ExamService;

@Service
public class ExamServiceImpl implements ExamService {

    @Autowired
    private ExamRepository examRepository;

    @Override
    public Exam saveExam(Exam exam) {
        return examRepository.save(exam);
    }

    @Override
    public Exam getExamById(int examId) {
        return examRepository.findById(examId)
                .orElseThrow(() -> new ExamNotFoundException("Exam Not Found"));
    }

    @Override
    public List<Exam> getAllExams() {
        return examRepository.findAll();
    }

    @Override
    public Exam updateExam(int examId, Exam exam) {

        Exam dbExam = getExamById(examId);

        dbExam.setExamName(exam.getExamName());
        dbExam.setExamType(exam.getExamType());
        dbExam.setExamDuration(exam.getExamDuration());
        dbExam.setExamFee(exam.getExamFee());

        return examRepository.save(dbExam);
    }

    @Override
    public String deleteExam(int examId) {

        Exam exam = getExamById(examId);
        examRepository.delete(exam);

        return "Exam Deleted Successfully";
    }

    @Override
    public List<Exam> getExamsByType(ExamType examType) {
        return examRepository.findByExamType(examType);
    }

}