package com.student.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class College {

	@Id
//	@GeneratedValue(strategy = GenerationType.AUTO)
	private int collegeId;

	@NotBlank
	private String collegeName;

	@NotBlank
	private String collegeAddress;

	@Size(min = 10, max = 10)
	private String collegePhoneNo;

	@Email
	@Column(unique = true)
	private String collegeEmail;
}