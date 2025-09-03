package com.gestor_reservas_espacio.repositories;


import java.util.List;
import java.util.Optional;

import com.gestor_reservas_espacio.model.User;

public interface UserRepository  {
    void saveUser(User user);
	Optional<User> findUserByIdentifierNumber(String identifierNumber);
	List<User> findAllUser(); 
	void deleteUserByIdentifierNumber(String identifierNumber);
	Optional<User> updateByUser(String identifierNumber);
}
