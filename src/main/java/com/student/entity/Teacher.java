package com.student.entity;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;

@Entity
@Data
@AllArgsConstructor
public class Teacher {
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private int teacherId;

	@NotBlank
	private String teacherName;

	@Positive
	private double teacherSalary;

	@Email
	@Column(unique = true)
	private String teacherEmail;

	@Size(min = 10, max = 10)
	private String teacherPhoneNo;
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name="account_id")
	private Account account;
	
	@ManyToOne(cascade = CascadeType.ALL)
	@JoinColumn(name="admin_id")
	private Admin admin;
	
	@ManyToOne(cascade = CascadeType.ALL)
	@JoinColumn(name="college_id")
	private College college;
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name="subject_id")
	private Subject subject;
	
	@ManyToMany(mappedBy = "teachers")
	private List<Student> students;
	
}
