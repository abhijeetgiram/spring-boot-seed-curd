package com.example.springbootseed.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.springbootseed.dto.ClubDTO;
import com.example.springbootseed.dto.ParticipantDTO;
import com.example.springbootseed.service.ClubService;

@RestController
@RequestMapping("/api/clubs")
public class ClubController {

	@Autowired
	private ClubService clubService;

	@PostMapping
	public ResponseEntity<ClubDTO> create(@RequestBody ClubDTO clubDTO) {
		return new ResponseEntity<ClubDTO>(clubService.create(clubDTO), HttpStatus.CREATED);
	}

	@PutMapping("{id}")
	public ResponseEntity<ClubDTO> update(@PathVariable String id, @RequestBody ClubDTO clubDTO) {
		return new ResponseEntity<ClubDTO>(clubService.update(id, clubDTO), HttpStatus.OK);
	}

	@GetMapping
	public ResponseEntity<List<ClubDTO>> findAll() {
		return new ResponseEntity<List<ClubDTO>>(clubService.findAll(), HttpStatus.OK);
	}
	
	@GetMapping("{id}")
	public ResponseEntity<ClubDTO> findById(@PathVariable String id) {
		return new ResponseEntity<ClubDTO>(clubService.findById(id), HttpStatus.OK);
	}

	@GetMapping("/draw/{id}")
	public ResponseEntity<ParticipantDTO> getDraw(@PathVariable String id) {
		return new ResponseEntity<ParticipantDTO>(clubService.getDraw(id), HttpStatus.OK);
	}

}
