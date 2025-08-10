package com.example.springbootseed.dto;

import java.util.List;

import org.springframework.data.annotation.Id;

public class ClubDTO {
	
	@Id
	private String id;
	
	private String userId;
	
	private String name;
	
	private List<ParticipantDTO> participantList;
	
	public ClubDTO(String id, String userId, String name, List<ParticipantDTO> participantList) {
		super();
		this.id = id;
		this.userId = userId;
		this.name = name;
		this.participantList = participantList;
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public List<ParticipantDTO> getParticipantList() {
		return participantList;
	}

	public void setParticipantList(List<ParticipantDTO> participantList) {
		this.participantList = participantList;
	}

}
