package com.student.serviceimplementation;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.student.entity.Subject;
import com.student.exception.SubjectNotFoundException;
import com.student.repository.SubjectRepository;
import com.student.service.SubjectService;

@Service
public class SubjectServiceImpl implements SubjectService {

    @Autowired
    private SubjectRepository subjectRepository;

    @Override
    public Subject saveSubject(Subject subject) {
        return subjectRepository.save(subject);
    }

    @Override
    public Subject getSubjectById(int subjectId) {
        return subjectRepository.findById(subjectId)
                .orElseThrow(() -> new SubjectNotFoundException("Subject Not Found"));
    }

    @Override
    public List<Subject> getAllSubjects() {
        return subjectRepository.findAll();
    }

    @Override
    public Subject updateSubject(int subjectId, Subject subject) {

        Subject dbSubject = getSubjectById(subjectId);

        dbSubject.setSubjectName(subject.getSubjectName());
        dbSubject.setSubjectDuration(subject.getSubjectDuration());

        return subjectRepository.save(dbSubject);
    }

    @Override
    public String deleteSubject(int subjectId) {

        Subject subject = getSubjectById(subjectId);
        subjectRepository.delete(subject);

        return "Subject Deleted Successfully";
    }

    @Override
    public Subject getSubjectByName(String subjectName) {

        return subjectRepository.findBySubjectName(subjectName)
                .orElseThrow(() -> new SubjectNotFoundException("Subject Not Found"));
    }

}