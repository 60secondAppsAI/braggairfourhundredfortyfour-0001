package com.braggairfourhundredfortyfour.service;

import java.util.List;
import java.util.Date;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.braggairfourhundredfortyfour.domain.HostVerification;
import com.braggairfourhundredfortyfour.dto.HostVerificationDTO;
import com.braggairfourhundredfortyfour.dto.HostVerificationSearchDTO;
import com.braggairfourhundredfortyfour.dto.HostVerificationPageDTO;
import com.braggairfourhundredfortyfour.dto.HostVerificationConvertCriteriaDTO;
import com.braggairfourhundredfortyfour.service.GenericService;
import com.braggairfourhundredfortyfour.dto.common.RequestDTO;
import com.braggairfourhundredfortyfour.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface HostVerificationService extends GenericService<HostVerification, Integer> {

	List<HostVerification> findAll();

	ResultDTO addHostVerification(HostVerificationDTO hostVerificationDTO, RequestDTO requestDTO);

	ResultDTO updateHostVerification(HostVerificationDTO hostVerificationDTO, RequestDTO requestDTO);

    Page<HostVerification> getAllHostVerifications(Pageable pageable);

    Page<HostVerification> getAllHostVerifications(Specification<HostVerification> spec, Pageable pageable);

	ResponseEntity<HostVerificationPageDTO> getHostVerifications(HostVerificationSearchDTO hostVerificationSearchDTO);
	
	List<HostVerificationDTO> convertHostVerificationsToHostVerificationDTOs(List<HostVerification> hostVerifications, HostVerificationConvertCriteriaDTO convertCriteria);

	HostVerificationDTO getHostVerificationDTOById(Integer hostVerificationId);



	
}
