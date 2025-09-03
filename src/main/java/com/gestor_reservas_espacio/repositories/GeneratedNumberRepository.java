package com.gestor_reservas_espacio.repositories;

import java.util.Optional;

import com.gestor_reservas_espacio.model.GeneratedNumber;

public interface GeneratedNumberRepository {
	Optional<GeneratedNumber> findGeneretedNumberById(String id);
	void saveGenerateNumber(GeneratedNumber generatedNumber);
}
