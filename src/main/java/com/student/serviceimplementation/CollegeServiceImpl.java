package com.student.serviceimplementation;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.student.entity.College;
import com.student.exception.CollegeNotFoundException;
import com.student.repository.CollegeRepository;
import com.student.service.CollegeService;

@Service
public class CollegeServiceImpl implements CollegeService {

    @Autowired
    private CollegeRepository collegeRepository;

    @Override
    public College saveCollege(College college) {
        return collegeRepository.save(college);
    }

    @Override
    public College getCollegeById(int collegeId) {
        return collegeRepository.findById(collegeId)
                .orElseThrow(() -> new CollegeNotFoundException("College Not Found"));
    }

    @Override
    public List<College> getAllColleges() {
        return collegeRepository.findAll();
    }

    @Override
    public College updateCollege(int collegeId, College college) {

        College dbCollege = getCollegeById(collegeId);

        dbCollege.setCollegeName(college.getCollegeName());
        dbCollege.setCollegeAddress(college.getCollegeAddress());
        dbCollege.setCollegeEmail(college.getCollegeEmail());
        dbCollege.setCollegePhoneNo(college.getCollegePhoneNo());

        return collegeRepository.save(dbCollege);
    }

    @Override
    public String deleteCollege(int collegeId) {

        College college = getCollegeById(collegeId);
        collegeRepository.delete(college);

        return "College Deleted Successfully";
    }

    @Override
    public College getCollegeByEmail(String collegeEmail) {

        return collegeRepository.findByCollegeEmail(collegeEmail)
                .orElseThrow(() -> new CollegeNotFoundException("College Not Found"));
    }

}