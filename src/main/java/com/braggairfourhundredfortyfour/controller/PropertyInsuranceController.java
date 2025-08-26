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

import com.braggairfourhundredfortyfour.domain.PropertyInsurance;
import com.braggairfourhundredfortyfour.dto.PropertyInsuranceDTO;
import com.braggairfourhundredfortyfour.dto.PropertyInsuranceSearchDTO;
import com.braggairfourhundredfortyfour.dto.PropertyInsurancePageDTO;
import com.braggairfourhundredfortyfour.service.PropertyInsuranceService;
import com.braggairfourhundredfortyfour.dto.common.RequestDTO;
import com.braggairfourhundredfortyfour.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/propertyInsurance")
@RestController
public class PropertyInsuranceController {

	private final static Logger logger = LoggerFactory.getLogger(PropertyInsuranceController.class);

	@Autowired
	PropertyInsuranceService propertyInsuranceService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<PropertyInsurance> getAll() {

		List<PropertyInsurance> propertyInsurances = propertyInsuranceService.findAll();
		
		return propertyInsurances;	
	}

	@GetMapping(value = "/{propertyInsuranceId}")
	@ResponseBody
	public PropertyInsuranceDTO getPropertyInsurance(@PathVariable Integer propertyInsuranceId) {
		
		return (propertyInsuranceService.getPropertyInsuranceDTOById(propertyInsuranceId));
	}

 	@RequestMapping(value = "/addPropertyInsurance", method = RequestMethod.POST)
	public ResponseEntity<?> addPropertyInsurance(@RequestBody PropertyInsuranceDTO propertyInsuranceDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = propertyInsuranceService.addPropertyInsurance(propertyInsuranceDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/propertyInsurances")
	public ResponseEntity<PropertyInsurancePageDTO> getPropertyInsurances(PropertyInsuranceSearchDTO propertyInsuranceSearchDTO) {
 
		return propertyInsuranceService.getPropertyInsurances(propertyInsuranceSearchDTO);
	}	

	@RequestMapping(value = "/updatePropertyInsurance", method = RequestMethod.POST)
	public ResponseEntity<?> updatePropertyInsurance(@RequestBody PropertyInsuranceDTO propertyInsuranceDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = propertyInsuranceService.updatePropertyInsurance(propertyInsuranceDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}





}
