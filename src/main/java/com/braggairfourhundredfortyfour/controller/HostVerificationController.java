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

import com.braggairfourhundredfortyfour.domain.HostVerification;
import com.braggairfourhundredfortyfour.dto.HostVerificationDTO;
import com.braggairfourhundredfortyfour.dto.HostVerificationSearchDTO;
import com.braggairfourhundredfortyfour.dto.HostVerificationPageDTO;
import com.braggairfourhundredfortyfour.service.HostVerificationService;
import com.braggairfourhundredfortyfour.dto.common.RequestDTO;
import com.braggairfourhundredfortyfour.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/hostVerification")
@RestController
public class HostVerificationController {

	private final static Logger logger = LoggerFactory.getLogger(HostVerificationController.class);

	@Autowired
	HostVerificationService hostVerificationService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<HostVerification> getAll() {

		List<HostVerification> hostVerifications = hostVerificationService.findAll();
		
		return hostVerifications;	
	}

	@GetMapping(value = "/{hostVerificationId}")
	@ResponseBody
	public HostVerificationDTO getHostVerification(@PathVariable Integer hostVerificationId) {
		
		return (hostVerificationService.getHostVerificationDTOById(hostVerificationId));
	}

 	@RequestMapping(value = "/addHostVerification", method = RequestMethod.POST)
	public ResponseEntity<?> addHostVerification(@RequestBody HostVerificationDTO hostVerificationDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = hostVerificationService.addHostVerification(hostVerificationDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/hostVerifications")
	public ResponseEntity<HostVerificationPageDTO> getHostVerifications(HostVerificationSearchDTO hostVerificationSearchDTO) {
 
		return hostVerificationService.getHostVerifications(hostVerificationSearchDTO);
	}	

	@RequestMapping(value = "/updateHostVerification", method = RequestMethod.POST)
	public ResponseEntity<?> updateHostVerification(@RequestBody HostVerificationDTO hostVerificationDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = hostVerificationService.updateHostVerification(hostVerificationDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}





}
