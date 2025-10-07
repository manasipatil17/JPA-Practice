package com.jpaLearnig.userDaoService;

import org.springframework.stereotype.Repository;

import com.jpaLearnig.entity.User1;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;


@Repository
@Transactional
public class UserDAOService {
	
	@PersistenceContext
	private EntityManager entityManager;
	

	public long insert(User1 user) {
		entityManager.persist(user);
	return user.getId();
}
}