package com.gestor_reservas_espacio.model;

import java.time.LocalDate;

import org.hibernate.validator.constraints.Length;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import lombok.AllArgsConstructor;
import lombok.Builder;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;


@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Builder
@Table(name = "USERS")
public class User {
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Long id;
	
	@Column(length=8,nullable=false)
	
	private String identifierNumber;
	@Column(length = 30,nullable = false)
	@NotBlank
	@Length(min = 3, max = 30, message = "The name must have a minimum length of 3 characters up to 30 characters")
	private String name;
	@NotBlank
	@Column(length = 30,nullable = false)
	@Length(min=3, max =30, message = "The name must have a minimum length of 3 characters up to 30 characters")
	private String lastName;

	@Column(length = 60, nullable = false)
	@Email
	private String email;
	@NotNull(message = "The date of birth is required")
	@Past(message = "The date of birth must be in the past")
	@Column(nullable = false)
	private LocalDate bornDate;
	@Enumerated(EnumType.STRING)
	@Column(length=150, nullable = false)
	@NotNull(message = "Nationality is mandatory")
	private Nationality nationality;
	@NotBlank
	@Column(length = 30, nullable = false)
	@Length(min = 8,max = 30, message="The password must have a minumum length of 8 characters up to 30 characters" )
	private String password;
	
}
