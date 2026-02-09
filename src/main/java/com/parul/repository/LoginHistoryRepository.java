package com.parul.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.parul.entity.LoginHistory;

public interface LoginHistoryRepository extends JpaRepository<LoginHistory, Long> {
	
	public List<LoginHistory> findByUserEmail(String userEmail);
	
	public List<LoginHistory> findByUserEmailOrderByLoginDateTime(String userEmail);
}
