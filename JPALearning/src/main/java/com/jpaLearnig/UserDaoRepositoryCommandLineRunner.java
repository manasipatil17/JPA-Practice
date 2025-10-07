package com.jpaLearnig;

import org.hibernate.annotations.Comment;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.jpaLearnig.entity.User1;
import com.jpaLearnig.userDaoService.UserDAOService;

@Component
public class UserDaoRepositoryCommandLineRunner implements CommandLineRunner{

	private static final Logger log = LoggerFactory.getLogger(UserDaoRepositoryCommandLineRunner.class);
	
	
	@Autowired
	private UserDAOService userDaoService;
	
	@Override
	public void run(String... args) throws Exception {
	User1 user = new User1("Jack", "Admin");
	long isert = userDaoService.insert(user);
	log.info("new user is created...");
	}

}
