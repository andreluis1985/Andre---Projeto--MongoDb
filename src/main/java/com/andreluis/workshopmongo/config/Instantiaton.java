package com.andreluis.workshopmongo.config;

import java.util.Arrays;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;

import com.andreluis.workshopmongo.domain.User;
import com.andreluis.workshopmongo.repository.UserRepository;


@Configuration
public class Instantiaton implements CommandLineRunner {
	
	@Autowired
	private UserRepository userRepository;

	@Override
	public void run(String... args) throws Exception {
		
		userRepository.deleteAll();
		
		User maria = new User (null ,"Maria" , "maria@gamil.com");
		User alex = new User (null ,"Alex" , "alex@gmail.com");
		User bob = new User (null ,"Bob" , "bob@gmil.com");
		
		userRepository.saveAll(Arrays.asList(maria , alex ,bob));
		
	}
}
