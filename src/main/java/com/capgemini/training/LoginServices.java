package com.capgemini.training;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class LoginServices {

	@Autowired
	LoginRepository repository;
	
	public UserEntity registerUser(UserEntity userEntity) {
		return repository.save(userEntity);
	}
}
