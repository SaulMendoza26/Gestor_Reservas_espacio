package com.gestor_reservas_espacio.repositories;

import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.gestor_reservas_espacio.model.GeneratedNumber;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
@Repository	
public class GeneratedNumberRepositoryImpl implements GeneratedNumberRepository {
	@PersistenceContext
	private EntityManager entityManager;

	@Override
	public Optional<GeneratedNumber> findGeneretedNumberById(String id) {
		return Optional.ofNullable(entityManager.find(GeneratedNumber.class, id));
	}

	@Override
	public void saveGenerateNumber(GeneratedNumber generatedNumber) {
		 entityManager.persist(generatedNumber);
	}

}
