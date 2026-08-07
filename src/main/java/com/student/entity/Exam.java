package com.student.entity;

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
public class Exam {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private int examId;

	@NotBlank
	private String examName;

	@Enumerated(EnumType.STRING)
	private ExamType examType;

	@Positive
	private int examDuration;

	@Positive
	private double examFee;
}