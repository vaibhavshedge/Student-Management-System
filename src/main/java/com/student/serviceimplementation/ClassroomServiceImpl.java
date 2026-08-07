package com.student.serviceimplementation;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.student.entity.Classroom;
import com.student.entity.ClassroomType;
import com.student.exception.ClassroomNotFoundException;
import com.student.repository.ClassroomRepository;
import com.student.service.ClassroomService;

@Service
public class ClassroomServiceImpl implements ClassroomService {

    @Autowired
    private ClassroomRepository classroomRepository;

    @Override
    public Classroom saveClassroom(Classroom classroom) {
        return classroomRepository.save(classroom);
    }

    @Override
    public Classroom getClassroomById(int classroomNo) {
        return classroomRepository.findById(classroomNo)
                .orElseThrow(() -> new ClassroomNotFoundException("Classroom Not Found"));
    }

    @Override
    public List<Classroom> getAllClassrooms() {
        return classroomRepository.findAll();
    }

    @Override
    public Classroom updateClassroom(int classroomNo, Classroom classroom) {

        Classroom dbClassroom = getClassroomById(classroomNo);

        dbClassroom.setClassroomCapacity(classroom.getClassroomCapacity());
        dbClassroom.setClassroomType(classroom.getClassroomType());

        return classroomRepository.save(dbClassroom);
    }

    @Override
    public String deleteClassroom(int classroomNo) {

        Classroom classroom = getClassroomById(classroomNo);
        classroomRepository.delete(classroom);

        return "Classroom Deleted Successfully";
    }

    @Override
    public List<Classroom> getClassroomsByType(ClassroomType classroomType) {
        return classroomRepository.findByClassroomType(classroomType);
    }

}