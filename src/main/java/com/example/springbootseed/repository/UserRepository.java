package com.example.springbootseed.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.repository.Repository;

import com.example.springbootseed.model.User;

public interface UserRepository extends Repository<User, String> {
	
	User save(User saved);
	
	List<User> findAll();
	
	Optional<User> findById(String id);
	
	void deleteById(String id);
	
}
