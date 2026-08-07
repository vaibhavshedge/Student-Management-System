package com.student.serviceimplementation;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.student.entity.PresentYear;
import com.student.entity.Student;
import com.student.exception.StudentNotFoundException;
import com.student.repository.StudentRepository;
import com.student.service.StudentService;

@Service
public class StudentServiceImpl implements StudentService {

    @Autowired
    private StudentRepository studentRepository;

    @Override
    public Student saveStudent(Student student) {

        return studentRepository.save(student);
    }

    @Override
    public Student getStudentById(int studentId) {

        return studentRepository.findById(studentId)
                .orElseThrow(() -> new StudentNotFoundException("Student Not Found"));
    }

    @Override
    public List<Student> getAllStudents() {

        return studentRepository.findAll();
    }

    @Override
    public Student updateStudent(int studentId, Student student) {

        Student dbStudent = studentRepository.findById(studentId)
                .orElseThrow(() -> new StudentNotFoundException("Student Not Found"));

        dbStudent.setStudentName(student.getStudentName());
        dbStudent.setStudentAge(student.getStudentAge());
        dbStudent.setStudentPhoneNo(student.getStudentPhoneNo());
        dbStudent.setStudentEmail(student.getStudentEmail());
        dbStudent.setPresentYear(student.getPresentYear());
        dbStudent.setStudentAddress(student.getStudentAddress());

        return studentRepository.save(dbStudent);
    }

    @Override
    public String deleteStudent(int studentId) {

        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new StudentNotFoundException("Student Not Found"));

        studentRepository.delete(student);

        return "Student Deleted Successfully";
    }

    @Override
    public Student getStudentByEmail(String studentEmail) {

        return studentRepository.findByStudentEmail(studentEmail)
                .orElseThrow(() -> new StudentNotFoundException("Student Not Found"));
    }

    @Override
    public List<Student> getStudentsByPresentYear(PresentYear presentYear) {

        return studentRepository.findByPresentYear(presentYear);
    }

}