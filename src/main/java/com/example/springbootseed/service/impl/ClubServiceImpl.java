package com.example.springbootseed.service.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Random;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.springbootseed.dto.ClubDTO;
import com.example.springbootseed.dto.ParticipantDTO;
import com.example.springbootseed.model.Club;
import com.example.springbootseed.repository.ClubRepository;
import com.example.springbootseed.service.ClubService;

@Service
public class ClubServiceImpl implements ClubService {
	
	@Autowired
	private ClubRepository clubRepository;
	
	@Override
	public ClubDTO create(ClubDTO clubDTO) {
		Club club = new Club();
		club.setUserId(clubDTO.getUserId());
		club.setName(clubDTO.getName());
		club.setParticipantList(clubDTO.getParticipantList());
		clubRepository.save(club);
		return clubDTO;
	}
	
	@Override
	public ClubDTO update(String id, ClubDTO clubDTO) {
		Optional<Club> clubOptional = clubRepository.findById(id);
		if(!clubOptional.isPresent()) {
			return null;
		}
		Club club = clubOptional.get();
		club.setName(clubDTO.getName());
		club.setParticipantList(clubDTO.getParticipantList());
		clubRepository.save(club);
		return clubDTO;
	}

	@Override
	public List<ClubDTO> findAll() {
		List<Club> clubList = clubRepository.findAll();
		List<ClubDTO> clubDTOList = new ArrayList<ClubDTO>();
		clubList.forEach(club -> {
			ClubDTO clubDTO = new ClubDTO(club.getId(), club.getUserId(), club.getName(), club.getParticipantList());
			clubDTOList.add(clubDTO);
		});
		return clubDTOList;
	}
	
	@Override
	public ClubDTO findById(String id) {
		Optional<Club> clubOptional = clubRepository.findById(id);
		if(!clubOptional.isPresent()) {
			return null;
		}
		return new ClubDTO(clubOptional.get().getId(), clubOptional.get().getName(), clubOptional.get().getUserId(), clubOptional.get().getParticipantList());
	}

	@Override
	public ParticipantDTO getDraw(String id) {
		Optional<Club> clubOptional = clubRepository.findById(id);
		if(!clubOptional.isPresent()) {
			return null;
		}
		return this.decideDraw(clubOptional);
	}
	
	private ParticipantDTO decideDraw(Optional<Club> clubOptional) {
		List<ParticipantDTO> participantList = new ArrayList<ParticipantDTO>();
		participantList = clubOptional.get().getParticipantList();
		List<ParticipantDTO> updatedParticipantList = participantList.stream().filter(article -> article.getIsLucky() == false).collect(Collectors.toList());
		
		Random rand = new Random();
		ParticipantDTO participantDTO;
		if(updatedParticipantList.size() == 0) {
			return null;
		}
		participantDTO = updatedParticipantList.get(rand.nextInt(updatedParticipantList.size()));
        participantDTO.setIsLucky(true);
        Club club = clubOptional.get();
		club.setParticipantList(participantList);
		clubRepository.save(club);
        return participantDTO;
	}

}
