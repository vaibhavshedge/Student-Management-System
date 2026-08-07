package com.student.service;

import java.util.List;

import com.student.entity.Classroom;
import com.student.entity.ClassroomType;

public interface ClassroomService {

    Classroom saveClassroom(Classroom classroom);

    Classroom getClassroomById(int classroomNo);

    List<Classroom> getAllClassrooms();

    Classroom updateClassroom(int classroomNo, Classroom classroom);

    String deleteClassroom(int classroomNo);

    List<Classroom> getClassroomsByType(ClassroomType classroomType);
}