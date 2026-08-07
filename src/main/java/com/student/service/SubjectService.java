package com.student.service;

import java.util.List;

import com.student.entity.Subject;

public interface SubjectService {

    Subject saveSubject(Subject subject);

    Subject getSubjectById(int subjectId);

    List<Subject> getAllSubjects();

    Subject updateSubject(int subjectId, Subject subject);

    String deleteSubject(int subjectId);

    Subject getSubjectByName(String subjectName);
}