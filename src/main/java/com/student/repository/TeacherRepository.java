package com.student.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.student.entity.Teacher;

public interface TeacherRepository extends JpaRepository<Teacher, Integer> {

    Optional<Teacher> findByTeacherEmail(String teacherEmail);

    List<Teacher> findByTeacherSalaryGreaterThan(double salary);

    @Query("select t from Teacher t where t.teacherName like %?1%")
    List<Teacher> searchTeacher(String name);

}