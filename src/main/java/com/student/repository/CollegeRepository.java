package com.student.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.student.entity.College;

public interface CollegeRepository extends JpaRepository<College, Integer> {

    Optional<College> findByCollegeEmail(String collegeEmail);
    

}