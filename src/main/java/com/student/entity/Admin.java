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
public class Admin {

	@Id
//	@GeneratedValue(strategy = GenerationType.AUTO)
	private int adminId;

	@Email
	@Column(unique = true)
	private String adminEmail;

	@NotBlank
	@Size(min = 8)
	private String adminPassword;

	@NotBlank
	private String adminDepartment;
}