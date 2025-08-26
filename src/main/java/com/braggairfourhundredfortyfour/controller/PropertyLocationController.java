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

import com.braggairfourhundredfortyfour.domain.PropertyLocation;
import com.braggairfourhundredfortyfour.dto.PropertyLocationDTO;
import com.braggairfourhundredfortyfour.dto.PropertyLocationSearchDTO;
import com.braggairfourhundredfortyfour.dto.PropertyLocationPageDTO;
import com.braggairfourhundredfortyfour.service.PropertyLocationService;
import com.braggairfourhundredfortyfour.dto.common.RequestDTO;
import com.braggairfourhundredfortyfour.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/propertyLocation")
@RestController
public class PropertyLocationController {

	private final static Logger logger = LoggerFactory.getLogger(PropertyLocationController.class);

	@Autowired
	PropertyLocationService propertyLocationService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<PropertyLocation> getAll() {

		List<PropertyLocation> propertyLocations = propertyLocationService.findAll();
		
		return propertyLocations;	
	}

	@GetMapping(value = "/{propertyLocationId}")
	@ResponseBody
	public PropertyLocationDTO getPropertyLocation(@PathVariable Integer propertyLocationId) {
		
		return (propertyLocationService.getPropertyLocationDTOById(propertyLocationId));
	}

 	@RequestMapping(value = "/addPropertyLocation", method = RequestMethod.POST)
	public ResponseEntity<?> addPropertyLocation(@RequestBody PropertyLocationDTO propertyLocationDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = propertyLocationService.addPropertyLocation(propertyLocationDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/propertyLocations")
	public ResponseEntity<PropertyLocationPageDTO> getPropertyLocations(PropertyLocationSearchDTO propertyLocationSearchDTO) {
 
		return propertyLocationService.getPropertyLocations(propertyLocationSearchDTO);
	}	

	@RequestMapping(value = "/updatePropertyLocation", method = RequestMethod.POST)
	public ResponseEntity<?> updatePropertyLocation(@RequestBody PropertyLocationDTO propertyLocationDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = propertyLocationService.updatePropertyLocation(propertyLocationDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}





}
