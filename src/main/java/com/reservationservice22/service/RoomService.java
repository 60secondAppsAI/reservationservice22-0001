package com.reservationservice22.service;

import java.util.List;
import java.util.Date;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.reservationservice22.domain.Room;
import com.reservationservice22.dto.RoomDTO;
import com.reservationservice22.dto.RoomSearchDTO;
import com.reservationservice22.dto.RoomPageDTO;
import com.reservationservice22.dto.RoomConvertCriteriaDTO;
import com.reservationservice22.service.GenericService;
import com.reservationservice22.dto.common.RequestDTO;
import com.reservationservice22.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface RoomService extends GenericService<Room, Integer> {

	List<Room> findAll();

	ResultDTO addRoom(RoomDTO roomDTO, RequestDTO requestDTO);

	ResultDTO updateRoom(RoomDTO roomDTO, RequestDTO requestDTO);

    Page<Room> getAllRooms(Pageable pageable);

    Page<Room> getAllRooms(Specification<Room> spec, Pageable pageable);

	ResponseEntity<RoomPageDTO> getRooms(RoomSearchDTO roomSearchDTO);
	
	List<RoomDTO> convertRoomsToRoomDTOs(List<Room> rooms, RoomConvertCriteriaDTO convertCriteria);

	RoomDTO getRoomDTOById(Integer roomId);



	
}
