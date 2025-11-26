package com.tecSchool.tecSchool.controller;

import com.tecSchool.tecSchool.dto.RoomDTO;
import com.tecSchool.tecSchool.dto.RoomRequest;
import com.tecSchool.tecSchool.entity.Room;
import com.tecSchool.tecSchool.enums.Grade;
import com.tecSchool.tecSchool.service.RoomService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/rooms")
public class RoomController {
	private final RoomService roomService;

	public RoomController(RoomService roomService) {
		this.roomService= roomService;
	}

	@PostMapping("/createRoom")
	public ResponseEntity<?> createRoom (@Valid @RequestBody RoomRequest request) {
		RoomDTO room = roomService.createRoom(request);

		return ResponseEntity.status(HttpStatus.CREATED).body(Map.of(
				"message", "Aula creada exitosamente",
				"room", room
		));
	}

	@GetMapping("/getRoomsRanking")
	public ResponseEntity<?> getRoomsOrder () {
		List<RoomDTO> rooms = roomService.getRoomsRanking();

		return ResponseEntity.status(HttpStatus.OK).body(Map.of(
				"message", "Ranking de aulas actualizado",
				"rooms", rooms
		));
	}

	@GetMapping("/getGrades")
	public ResponseEntity<?> getGrades () {
		List<Map<String,String>> grades = Grade.toList();
		return ResponseEntity.status(HttpStatus.OK).body(Map.of(
				"message", "Lista de grados",
				"grades", grades
		));
	}

	@GetMapping("/getRoomsByTeacher/{id}")
	public ResponseEntity<?> getRoomsByTeacher (@PathVariable UUID id) {
		List<RoomDTO> rooms = roomService.getRoomsByTeacher(id);
		return ResponseEntity.status(HttpStatus.OK).body(Map.of(
				"message", "Lista de Aulas del profesor",
				"rooms", rooms
		));
	}

	@GetMapping("/getRooms")
	public ResponseEntity<?> getRooms () {
		List<RoomDTO> rooms = roomService.getRooms();
		return ResponseEntity.status(HttpStatus.OK).body(Map.of(
				"message", "Lista de Aulas",
				"rooms", rooms
		));
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<?> deleteRoomById (@PathVariable UUID roomId) {
		RoomDTO room = roomService.deleteRoom(roomId);
		return ResponseEntity.status(HttpStatus.OK).body(Map.of(
				"message", "Aula eliminada",
				"room", room
		));
	}
}
