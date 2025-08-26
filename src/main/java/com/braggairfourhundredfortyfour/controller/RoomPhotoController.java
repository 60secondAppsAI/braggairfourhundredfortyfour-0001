package com.braggairfourhundredfortyfour.controller;

import java.io.IOException;
import java.text.MessageFormat;
import java.util.List;
import java.util.ArrayList;
import java.time.LocalDate;
import java.time.ZoneId;


import com.braggairfourhundredfortyfour.util.Util;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.sql.Timestamp;
import java.util.Date;

import com.braggairfourhundredfortyfour.domain.RoomPhoto;
import com.braggairfourhundredfortyfour.dto.RoomPhotoDTO;
import com.braggairfourhundredfortyfour.dto.RoomPhotoSearchDTO;
import com.braggairfourhundredfortyfour.dto.RoomPhotoPageDTO;
import com.braggairfourhundredfortyfour.service.RoomPhotoService;
import com.braggairfourhundredfortyfour.dto.common.RequestDTO;
import com.braggairfourhundredfortyfour.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/roomPhoto")
@RestController
public class RoomPhotoController {

	private final static Logger logger = LoggerFactory.getLogger(RoomPhotoController.class);

	@Autowired
	RoomPhotoService roomPhotoService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<RoomPhoto> getAll() {

		List<RoomPhoto> roomPhotos = roomPhotoService.findAll();
		
		return roomPhotos;	
	}

	@GetMapping(value = "/{roomPhotoId}")
	@ResponseBody
	public RoomPhotoDTO getRoomPhoto(@PathVariable Integer roomPhotoId) {
		
		return (roomPhotoService.getRoomPhotoDTOById(roomPhotoId));
	}

 	@RequestMapping(value = "/addRoomPhoto", method = RequestMethod.POST)
	public ResponseEntity<?> addRoomPhoto(@RequestBody RoomPhotoDTO roomPhotoDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = roomPhotoService.addRoomPhoto(roomPhotoDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/roomPhotos")
	public ResponseEntity<RoomPhotoPageDTO> getRoomPhotos(RoomPhotoSearchDTO roomPhotoSearchDTO) {
 
		return roomPhotoService.getRoomPhotos(roomPhotoSearchDTO);
	}	

	@RequestMapping(value = "/updateRoomPhoto", method = RequestMethod.POST)
	public ResponseEntity<?> updateRoomPhoto(@RequestBody RoomPhotoDTO roomPhotoDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = roomPhotoService.updateRoomPhoto(roomPhotoDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}





}
