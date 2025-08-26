package com.braggairfourhundredfortyfour.service;

import java.util.List;
import java.util.Date;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.braggairfourhundredfortyfour.domain.Room;
import com.braggairfourhundredfortyfour.dto.RoomDTO;
import com.braggairfourhundredfortyfour.dto.RoomSearchDTO;
import com.braggairfourhundredfortyfour.dto.RoomPageDTO;
import com.braggairfourhundredfortyfour.dto.RoomConvertCriteriaDTO;
import com.braggairfourhundredfortyfour.service.GenericService;
import com.braggairfourhundredfortyfour.dto.common.RequestDTO;
import com.braggairfourhundredfortyfour.dto.common.ResultDTO;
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
