package com.example.springbootseed.dto;

public class ParticipantDTO {
	
	private Number id;

	private String name;
	
	private Boolean isLucky;
	
	public ParticipantDTO(Number id, String name, Boolean isLucky) {
		super();
		this.id = id;
		this.name = name;
		this.isLucky = isLucky;
	}

	public Number getId() {
		return id;
	}

	public void setId(Number id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Boolean getIsLucky() {
		return isLucky;
	}

	public void setIsLucky(Boolean isLucky) {
		this.isLucky = isLucky;
	}

}
