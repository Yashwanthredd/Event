package com.eventmanagement.Service;

import org.springframework.stereotype.Service;

import com.eventmanagement.entity.User;

@Service
public interface UserService {
	User registerUser(User user);
	boolean isEmailRegistered(String email);
	User getUserByEmail(String email);
	User updateUserPassword(String email, String newPassword);
	User getUserById(Long id);
	User updateUserDetails(Long id, User user);
	void deleteUser(Long id);
}
