package com.example.springbootseed.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.springbootseed.dto.UserDTO;

@Service
public interface UserService {
	
	UserDTO create(UserDTO userDTO);
	
	UserDTO update(String id, UserDTO userDTO);
	
	List<UserDTO> findAll();
	
	UserDTO findById(String id);
	
	UserDTO delete(String id);
	
	UserDTO deleteById(String id);

}
