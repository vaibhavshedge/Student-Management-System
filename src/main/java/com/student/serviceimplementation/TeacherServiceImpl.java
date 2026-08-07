package com.student.serviceimplementation;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.student.entity.Teacher;
import com.student.exception.TeacherNotFoundException;
import com.student.repository.TeacherRepository;
import com.student.service.TeacherService;

@Service
public class TeacherServiceImpl implements TeacherService {

    @Autowired
    private TeacherRepository teacherRepository;

    @Override
    public Teacher saveTeacher(Teacher teacher) {
        return teacherRepository.save(teacher);
    }

    @Override
    public Teacher getTeacherById(int teacherId) {
        return teacherRepository.findById(teacherId)
                .orElseThrow(() -> new TeacherNotFoundException("Teacher Not Found"));
    }

    @Override
    public List<Teacher> getAllTeachers() {
        return teacherRepository.findAll();
    }

    @Override
    public Teacher updateTeacher(int teacherId, Teacher teacher) {

        Teacher dbTeacher = getTeacherById(teacherId);

        dbTeacher.setTeacherName(teacher.getTeacherName());
        dbTeacher.setTeacherSalary(teacher.getTeacherSalary());
        dbTeacher.setTeacherEmail(teacher.getTeacherEmail());
        dbTeacher.setTeacherPhoneNo(teacher.getTeacherPhoneNo());

        return teacherRepository.save(dbTeacher);
    }

    @Override
    public String deleteTeacher(int teacherId) {

        Teacher teacher = getTeacherById(teacherId);
        teacherRepository.delete(teacher);

        return "Teacher Deleted Successfully";
    }

    @Override
    public Teacher getTeacherByEmail(String teacherEmail) {

        return teacherRepository.findByTeacherEmail(teacherEmail)
                .orElseThrow(() -> new TeacherNotFoundException("Teacher Not Found"));
    }

    @Override
    public List<Teacher> getTeachersBySalary(double salary) {
        return teacherRepository.findByTeacherSalaryGreaterThan(salary);
    }

}