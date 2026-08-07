package com.student.service;

import java.util.List;

import com.student.entity.College;

public interface CollegeService {

    College saveCollege(College college);

    College getCollegeById(int collegeId);

    List<College> getAllColleges();

    College updateCollege(int collegeId, College college);

    String deleteCollege(int collegeId);

    College getCollegeByEmail(String collegeEmail);
}