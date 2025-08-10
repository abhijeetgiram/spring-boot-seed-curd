package com.example.springbootseed.service.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.springbootseed.dto.UserDTO;
import com.example.springbootseed.model.User;
import com.example.springbootseed.repository.UserRepository;
import com.example.springbootseed.service.UserService;

@Service
public class UserServiceImpl implements UserService	 {
	
	@Autowired
	private UserRepository userRepository;

	@Override
	public UserDTO create(UserDTO userDTO) {
		User user = new User();
		user.setId(userDTO.getId());
		user.setName(userDTO.getName());
		user.setType(userDTO.getType());
		user.setStatus(userDTO.getStatus());
		userRepository.save(user);
		return userDTO;
	}

	@Override
	public UserDTO update(String id, UserDTO userDTO) {
		Optional<User> userOptional = userRepository.findById(id);
		if(!userOptional.isPresent()) {
			return null;
		}
		User user = userOptional.get();
		user.setId(userDTO.getId());
		user.setName(userDTO.getName());
		userRepository.save(user);
		return userDTO;
	}
	
	@Override
	public List<UserDTO> findAll() {
		List<User> userList = userRepository.findAll();
		List<UserDTO> userDTOList = new ArrayList<>();
		userList.forEach(user -> {
			UserDTO userDTO = new UserDTO(user.getId(), user.getName(), user.getType(), user.getStatus());
			userDTOList.add(userDTO);
		});
		return userDTOList;
	}

	@Override
	public UserDTO findById(String id) {
		Optional<User> optional = userRepository.findById(id);
		if(!optional.isPresent()) {
			return null;
		}
		UserDTO userDTO = new UserDTO(optional.get().getId(), optional.get().getName(), optional.get().getType(), optional.get().getStatus());
		return userDTO;
	}
	
	@Override
	public UserDTO delete(String id) {
		// TODO Auto-generated method stub
		return null;
	}
	
	@Override
	public UserDTO deleteById(String id) {
		userRepository.deleteById(id);
		return null;
	}
	
}
