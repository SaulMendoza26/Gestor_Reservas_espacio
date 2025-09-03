package com.gestor_reservas_espacio.repositories;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.gestor_reservas_espacio.model.User;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

@Repository
public class UserRepositoryImpl implements UserRepository {
	@PersistenceContext
	private EntityManager entityManager;

	@Override
	public void saveUser(User user) {
		entityManager.persist(user);
	}

	@Override
	public Optional<User> findUserByIdentifierNumber(String identifierNumber) {
		// TODO Auto-generated method stub
		return Optional.empty();
	}

	@Override
	public List<User> findAllUser() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void deleteUserByIdentifierNumber(String identifierNumber) {
		// TODO Auto-generated method stub

	}

	@Override
	public Optional<User> updateByUser(String identifierNumber) {
		// TODO Auto-generated method stub
		return Optional.empty();
	}

}
