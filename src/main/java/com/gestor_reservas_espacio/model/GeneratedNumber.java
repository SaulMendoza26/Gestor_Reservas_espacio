package com.gestor_reservas_espacio.model;

import org.springframework.stereotype.Component;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name="GENERATEDNUMBERS")
public class GeneratedNumber {
	@Id
	@Column(length = 10,nullable = false)
	private String name_user;
	@Column(nullable = false)
	private Long value_user;
}
