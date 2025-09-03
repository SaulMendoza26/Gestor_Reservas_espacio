package com.gestor_reservas_espacio.service;

import java.util.List;
import java.util.Optional;

import com.gestor_reservas_espacio.model.User;

public interface UserService {
	void saveUserService(User user);
	Optional<User> findUserByIdentifierNumberService(String identifierNumber);
	List<User> findAllUserService(); 
	void deleteUserByIdentifierNumberService(String identifierNumber);
	Optional<User> updateByUserService(String identifierNumber);
}
