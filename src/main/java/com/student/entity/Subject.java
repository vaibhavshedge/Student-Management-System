package com.student.entity;

import java.util.List;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Subject {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private int subjectId;

	@NotBlank
	@Column(unique = true)
	private String subjectName;

	@Positive
	private int subjectDuration;
	
	@OneToOne(mappedBy = "subject")
	private Teacher teacher;
	
	@ManyToMany(mappedBy = "subjects")
	private List<Student> students;
}