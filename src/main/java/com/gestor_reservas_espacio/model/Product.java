package com.gestor_reservas_espacio.model;

import org.hibernate.validator.constraints.Length;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Table(name="PRODUCTS")
public class Product {
	@Id
	@GeneratedValue(strategy =GenerationType.AUTO )
	private Long id;
	@Column(length = 50, nullable = false)
	@Length(min = 3, max = 50 )
	private String name;
	@Column(length = 1000, nullable = false)
	@Length(min = 3, max = 1000)
	private String description;
	private double price;
	private String imageURL;
	
}
