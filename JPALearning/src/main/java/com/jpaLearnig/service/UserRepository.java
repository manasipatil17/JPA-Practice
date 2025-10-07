package com.jpaLearnig.service;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jpaLearnig.entity.User1;

public interface UserRepository extends JpaRepository<User1, Long> {

}
