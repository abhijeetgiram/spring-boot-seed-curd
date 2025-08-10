package com.example.springbootseed.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.springbootseed.dto.ClubDTO;
import com.example.springbootseed.dto.ParticipantDTO;

@Service
public interface ClubService {
	
	ClubDTO create(ClubDTO clubDTO);
	
	ClubDTO update(String id, ClubDTO clubDTO);
	
	List<ClubDTO> findAll();
	
	ClubDTO findById(String id);
	
	ParticipantDTO getDraw(String id);

}
