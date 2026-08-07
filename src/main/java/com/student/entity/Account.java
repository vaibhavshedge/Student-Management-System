package com.student.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Account {

	@Id
//	@GeneratedValue(strategy = GenerationType.AUTO)
	private int accountId;

	@Enumerated(EnumType.STRING)
	private AccountType accountType;

	@NotBlank
	@Column(unique = true)
	private String bankAccountNo;
}