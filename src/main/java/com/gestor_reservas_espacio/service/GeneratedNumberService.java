package com.gestor_reservas_espacio.service;

import java.util.Optional;

import com.gestor_reservas_espacio.model.GeneratedNumber;

public interface GeneratedNumberService {
	
	String getNextId(String id);
}
