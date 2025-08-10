package com.example.springbootseed.model;

import java.util.List;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;

import com.example.springbootseed.dto.ParticipantDTO;

@Document(collection = "clubs")
public class Club {
	
	@Id
	private String id;
	
	private String userId;
	
	private String name;
	
	private List<ParticipantDTO> participantList;
	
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
