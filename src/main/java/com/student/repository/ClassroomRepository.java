package com.student.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.student.entity.Classroom;
import com.student.entity.ClassroomType;

public interface ClassroomRepository extends JpaRepository<Classroom, Integer> {

    List<Classroom> findByClassroomType(ClassroomType classroomType);

}