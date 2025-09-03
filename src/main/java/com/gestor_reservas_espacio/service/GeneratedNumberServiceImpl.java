package com.gestor_reservas_espacio.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.gestor_reservas_espacio.model.GeneratedNumber;
import com.gestor_reservas_espacio.repositories.GeneratedNumberRepository;

@Service
public class GeneratedNumberServiceImpl implements GeneratedNumberService {
	@Autowired
	private GeneratedNumberRepository generatedNumberRepository;

	@Override
	@Transactional
	public String getNextId(String id) {
		Optional<GeneratedNumber> generatedNumber = Optional.ofNullable(
				generatedNumberRepository.findGeneretedNumberById(id).orElseThrow(() -> new RuntimeException("")));
		Long newValue = generatedNumber.get().getValue_user() + 1;
		generatedNumber.get().setValue_user(newValue);
		generatedNumberRepository.saveGenerateNumber(generatedNumber.get());
		String newValueFormat = String.format("%03d", newValue);
		return id + "-" + newValueFormat;

	}

}
