package com.student.entity;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;

@Entity
@Data
@AllArgsConstructor
public class Student {
	@Id
//	@GeneratedValue(strategy = GenerationType.AUTO)
	private int studentId;

	@NotBlank
	private String studentName;

	@Min(18)
	private int studentAge;

	@Size(min = 10, max = 10)
	@Column(unique = true)
	private String studentPhoneNo;

	@Email
	@Column(unique = true)
	private String studentEmail;

	@Enumerated(EnumType.STRING)
	private PresentYear presentYear;

	@NotBlank
	private String studentAddress;

	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "account_id")
	private Account account;
	
	@ManyToOne(cascade = CascadeType.ALL)
	@JoinColumn(name="admin_id")
	private Admin admin;
	
	@ManyToOne(cascade = CascadeType.ALL)
	@JoinColumn(name="college_id")
	private College college;
	
	@OneToMany(cascade = CascadeType.ALL)
	@JoinColumn(name="student_id")
	private List<Exam> exams;
	
	@ManyToMany(cascade = CascadeType.ALL)
	@JoinTable(
	        name="student_subject",
	        joinColumns=@JoinColumn(name="student_id"),
	        inverseJoinColumns=@JoinColumn(name="subject_id")
	)
	@JsonIgnore
	private List<Subject> subjects;
	
	@ManyToMany(cascade = CascadeType.ALL)
	@JoinTable(
	        name="student_teacher",
	        joinColumns=@JoinColumn(name="student_id"),
	        inverseJoinColumns=@JoinColumn(name="teacher_id")
	)
	@JsonIgnore
	private List<Teacher> teachers;
}
