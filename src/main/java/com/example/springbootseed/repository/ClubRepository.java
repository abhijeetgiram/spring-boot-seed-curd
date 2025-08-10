package com.example.springbootseed.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.repository.Repository;

import com.example.springbootseed.model.Club;

public interface ClubRepository extends Repository<Club, String> {
	
	Club save(Club club);
	
	List<Club> findAll();
	
	Optional<Club> findById(String id);
	
	void deleteById(String id);

}
