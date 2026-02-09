package com.parul.service;

import java.time.LocalDateTime;
import java.util.List;

import org.apache.commons.collections.CollectionUtils;
import org.springframework.stereotype.Service;

import com.parul.entity.LoginHistory;
import com.parul.entity.User;
import com.parul.repository.LoginHistoryRepository;
import com.parul.repository.UserRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class DbService {
	
	private final UserRepository userRepository;
	private final LoginHistoryRepository loginHistoryRepository;

	public User getUserByEmail(String userEmail) {
		List<User> users = userRepository.findByEmail(userEmail);
		if (CollectionUtils.isEmpty(users)) {
			return null;
		} else if (users.size() > 1) {
			log.error("Duplicate user found!: " + userEmail);
		}
		return users.get(0);
	}
	
	public List<LoginHistory> getLoginHistoryByUserEmail(String userEmail) {
		return loginHistoryRepository.findByUserEmailOrderByLoginDateTime(userEmail);
	}
	
	public User saveUser(User user) {
		return userRepository.save(user);
	}
	
	@Transactional
	public User saveUserAndUserHistory(User user) {
		User savedUser = userRepository.save(user);
		saveLoginHistory(savedUser.getEmail());
		return userRepository.save(savedUser);
	}
	
	public void saveLoginHistory(String userEmail) {
		LoginHistory loginHistory = new LoginHistory();
		loginHistory.setUserEmail(userEmail);
		loginHistory.setLoginDateTime(LocalDateTime.now());
		//TODO add other stats
		loginHistoryRepository.save(loginHistory);
	}
	
	
	public User loginActivities(User user) {
		saveLoginHistory(user.getEmail());
		return user;
	}
	
}
