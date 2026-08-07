package com.student.service;

import java.util.List;

import com.student.entity.Teacher;

public interface TeacherService {

    Teacher saveTeacher(Teacher teacher);

    Teacher getTeacherById(int teacherId);

    List<Teacher> getAllTeachers();

    Teacher updateTeacher(int teacherId, Teacher teacher);

    String deleteTeacher(int teacherId);

    Teacher getTeacherByEmail(String teacherEmail);

    List<Teacher> getTeachersBySalary(double salary);
}