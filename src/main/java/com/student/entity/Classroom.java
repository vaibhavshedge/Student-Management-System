package com.student.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Classroom {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int classroomNo;

    @Positive
    private int classroomCapacity;

    @Enumerated(EnumType.STRING)
    private ClassroomType classroomType;
}