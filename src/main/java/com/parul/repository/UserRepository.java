package com.parul.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.parul.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {
	
	public List<User> findByEmail(String userEmail);
	
}
