package com.eventmanagement.ServiceImpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.eventmanagement.Repository.UserRepository;
import com.eventmanagement.Service.UserService;
import com.eventmanagement.entity.User;

@Service
public class UserImpl implements UserService {
	
	@Autowired
	private UserRepository userRepository;

	@Override
	public User registerUser(User user) {
		return userRepository.save(user);
	}

	@Override
	public boolean isEmailRegistered(String email) {
		return userRepository.existsByEmail(email);
	}

	@Override
	public User getUserByEmail(String email) {
	    return userRepository.findByEmail(email).orElse(null);
	}


	@Override
	public User updateUserPassword(String email, String newPassword) {
	    User user = userRepository.findByEmail(email).orElse(null);
	    if (user == null) {
	        return null;
	    } 
	    return userRepository.save(user);
	}


	@Override
	public User getUserById(Long id) {
		return userRepository.findById(id).orElse(null);
	}

	@Override
	public User updateUserDetails(Long id, User user) {
	    User existingUser = userRepository.findById(id).orElse(null);
	    if (existingUser == null) {
	        return null;
	    }
	    return userRepository.save(existingUser);
	}


	@Override
	public void deleteUser(Long id) {
		User existingUser = userRepository.findById(id).orElse(null);
		if (existingUser != null) {
			userRepository.deleteById(id);
	    }
	    return;
	}

}
