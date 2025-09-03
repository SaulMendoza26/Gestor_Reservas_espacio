package com.gestor_reservas_espacio.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.gestor_reservas_espacio.model.User;
import com.gestor_reservas_espacio.repositories.UserRepository;


@Service
public class UserServiceImpl implements UserService {

	@Autowired
	private UserRepository userRepository; 
	@Autowired
	private GeneratedNumberService generatedNumberService;
	@Override
	@Transactional
	public void saveUserService(User user) {
		user.setIdentifierNumber(generatedNumberService.getNextId("USER"));
		userRepository.saveUser(user);
	}

	@Override
	public Optional<User> findUserByIdentifierNumberService(String identifierNumber) {
		// TODO Auto-generated method stub
		return Optional.empty();
	}

	@Override
	public List<User> findAllUserService() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void deleteUserByIdentifierNumberService(String identifierNumber) {
		// TODO Auto-generated method stub

	}

	@Override
	public Optional<User> updateByUserService(String identifierNumber) {
		// TODO Auto-generated method stub
		return Optional.empty();
	}

}
