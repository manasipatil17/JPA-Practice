package com.jpaLearnig;

import java.util.List;
import java.util.Optional;

import org.hibernate.annotations.Comment;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.jpaLearnig.entity.User1;
import com.jpaLearnig.service.UserRepository;
import com.jpaLearnig.userDaoService.UserDAOService;

@Component
public class UserRepositoryServiceCommandLineRunner implements CommandLineRunner{

	private static final Logger log = LoggerFactory.getLogger(UserRepositoryServiceCommandLineRunner.class);
	
	
	@Autowired
	private UserRepository userRepository;
	
	@Override
	public void run(String... args) throws Exception {
	User1 user = new User1("Jill", "Admin");
	userRepository.save(user);
	log.info("new user is created..."+ user);
	Optional<User1> userWithIdOne = userRepository.findById(1L);
log.info("User is retrieved : " +userWithIdOne);

List<User1> users= userRepository.findAll();
log.info("All users :" +users);
	}

}
