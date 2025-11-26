package com.tecSchool.tecSchool.dto;

import java.util.List;

public class StudentDTO {
	private UserDTO info;
	private double prom;
	private String roomId;

	public double getProm() {
		return prom;
	}
	public void setProm(double prom) {
		this.prom = prom;
	}

	public UserDTO getInfo() {
		return info;
	}
	public void setInfo(UserDTO info) {
		this.info = info;
	}

	public String getRoomId() {
		return roomId;
	}
	public void setRoomId(String roomId) {
		this.roomId = roomId;
	}
}
