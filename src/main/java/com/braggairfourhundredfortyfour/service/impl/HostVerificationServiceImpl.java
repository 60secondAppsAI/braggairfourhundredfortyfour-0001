package com.braggairfourhundredfortyfour.service.impl;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;
import com.braggairfourhundredfortyfour.dao.GenericDAO;
import com.braggairfourhundredfortyfour.service.GenericService;
import com.braggairfourhundredfortyfour.service.impl.GenericServiceImpl;
import com.braggairfourhundredfortyfour.dao.HostVerificationDAO;
import com.braggairfourhundredfortyfour.domain.HostVerification;
import com.braggairfourhundredfortyfour.dto.HostVerificationDTO;
import com.braggairfourhundredfortyfour.dto.HostVerificationSearchDTO;
import com.braggairfourhundredfortyfour.dto.HostVerificationPageDTO;
import com.braggairfourhundredfortyfour.dto.HostVerificationConvertCriteriaDTO;
import com.braggairfourhundredfortyfour.dto.common.RequestDTO;
import com.braggairfourhundredfortyfour.dto.common.ResultDTO;
import com.braggairfourhundredfortyfour.service.HostVerificationService;
import com.braggairfourhundredfortyfour.util.ControllerUtils;


@Service
public class HostVerificationServiceImpl extends GenericServiceImpl<HostVerification, Integer> implements HostVerificationService {

    private final static Logger logger = LoggerFactory.getLogger(HostVerificationServiceImpl.class);

	@Autowired
	HostVerificationDAO hostVerificationDao;

	

	@Override
	public GenericDAO<HostVerification, Integer> getDAO() {
		return (GenericDAO<HostVerification, Integer>) hostVerificationDao;
	}
	
	public List<HostVerification> findAll () {
		List<HostVerification> hostVerifications = hostVerificationDao.findAll();
		
		return hostVerifications;	
		
	}

	public ResultDTO addHostVerification(HostVerificationDTO hostVerificationDTO, RequestDTO requestDTO) {

		HostVerification hostVerification = new HostVerification();

		hostVerification.setHostVerificationId(hostVerificationDTO.getHostVerificationId());

		hostVerification.setHostId(hostVerificationDTO.getHostId());

		hostVerification.setVerificationType(hostVerificationDTO.getVerificationType());

		hostVerification.setIsVerified(hostVerificationDTO.getIsVerified());

		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());
		
		hostVerification = hostVerificationDao.save(hostVerification);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<HostVerification> getAllHostVerifications(Pageable pageable) {
		return hostVerificationDao.findAll(pageable);
	}

	public Page<HostVerification> getAllHostVerifications(Specification<HostVerification> spec, Pageable pageable) {
		return hostVerificationDao.findAll(spec, pageable);
	}

	public ResponseEntity<HostVerificationPageDTO> getHostVerifications(HostVerificationSearchDTO hostVerificationSearchDTO) {
	
			Integer hostVerificationId = hostVerificationSearchDTO.getHostVerificationId(); 
 			Integer hostId = hostVerificationSearchDTO.getHostId(); 
 			String verificationType = hostVerificationSearchDTO.getVerificationType(); 
 			String isVerified = hostVerificationSearchDTO.getIsVerified(); 
 			String sortBy = hostVerificationSearchDTO.getSortBy();
			String sortOrder = hostVerificationSearchDTO.getSortOrder();
			String searchQuery = hostVerificationSearchDTO.getSearchQuery();
			Integer page = hostVerificationSearchDTO.getPage();
			Integer size = hostVerificationSearchDTO.getSize();

	        Specification<HostVerification> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, hostVerificationId, "hostVerificationId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, hostId, "hostId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, verificationType, "verificationType"); 
			
			spec = ControllerUtils.andIfNecessary(spec, isVerified, "isVerified"); 
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

             cb.like(cb.lower(root.get("verificationType")), "%" + searchQuery.toLowerCase() + "%") 
             , cb.like(cb.lower(root.get("isVerified")), "%" + searchQuery.toLowerCase() + "%") 
		));}
		
		Sort sort = Sort.unsorted();
		if (sortBy != null && !sortBy.isEmpty() && sortOrder != null && !sortOrder.isEmpty()) {
			if (sortOrder.equalsIgnoreCase("asc")) {
				sort = Sort.by(sortBy).ascending();
			} else if (sortOrder.equalsIgnoreCase("desc")) {
				sort = Sort.by(sortBy).descending();
			}
		}
		Pageable pageable = PageRequest.of(page, size, sort);

		Page<HostVerification> hostVerifications = this.getAllHostVerifications(spec, pageable);
		
		//System.out.println(String.valueOf(hostVerifications.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(hostVerifications.getTotalPages()));
		
		List<HostVerification> hostVerificationsList = hostVerifications.getContent();
		
		HostVerificationConvertCriteriaDTO convertCriteria = new HostVerificationConvertCriteriaDTO();
		List<HostVerificationDTO> hostVerificationDTOs = this.convertHostVerificationsToHostVerificationDTOs(hostVerificationsList,convertCriteria);
		
		HostVerificationPageDTO hostVerificationPageDTO = new HostVerificationPageDTO();
		hostVerificationPageDTO.setHostVerifications(hostVerificationDTOs);
		hostVerificationPageDTO.setTotalElements(hostVerifications.getTotalElements());
		return ResponseEntity.ok(hostVerificationPageDTO);
	}

	public List<HostVerificationDTO> convertHostVerificationsToHostVerificationDTOs(List<HostVerification> hostVerifications, HostVerificationConvertCriteriaDTO convertCriteria) {
		
		List<HostVerificationDTO> hostVerificationDTOs = new ArrayList<HostVerificationDTO>();
		
		for (HostVerification hostVerification : hostVerifications) {
			hostVerificationDTOs.add(convertHostVerificationToHostVerificationDTO(hostVerification,convertCriteria));
		}
		
		return hostVerificationDTOs;

	}
	
	public HostVerificationDTO convertHostVerificationToHostVerificationDTO(HostVerification hostVerification, HostVerificationConvertCriteriaDTO convertCriteria) {
		
		HostVerificationDTO hostVerificationDTO = new HostVerificationDTO();

		hostVerificationDTO.setHostVerificationId(hostVerification.getHostVerificationId());

		hostVerificationDTO.setHostId(hostVerification.getHostId());

		hostVerificationDTO.setVerificationType(hostVerification.getVerificationType());

		hostVerificationDTO.setIsVerified(hostVerification.getIsVerified());
		
		return hostVerificationDTO;
	}

	public ResultDTO updateHostVerification(HostVerificationDTO hostVerificationDTO, RequestDTO requestDTO) {
		
		HostVerification hostVerification = hostVerificationDao.getById(hostVerificationDTO.getHostVerificationId());
		
		hostVerification.setHostVerificationId(ControllerUtils.setValue(hostVerification.getHostVerificationId(), hostVerificationDTO.getHostVerificationId()));
		
		hostVerification.setHostId(ControllerUtils.setValue(hostVerification.getHostId(), hostVerificationDTO.getHostId()));
		
		hostVerification.setVerificationType(ControllerUtils.setValue(hostVerification.getVerificationType(), hostVerificationDTO.getVerificationType()));
		
		hostVerification.setIsVerified(ControllerUtils.setValue(hostVerification.getIsVerified(), hostVerificationDTO.getIsVerified()));

        hostVerification = hostVerificationDao.save(hostVerification);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public HostVerificationDTO getHostVerificationDTOById(Integer hostVerificationId) {
	
		HostVerification hostVerification = hostVerificationDao.getById(hostVerificationId);
		
		HostVerificationConvertCriteriaDTO convertCriteria = new HostVerificationConvertCriteriaDTO();
		return(this.convertHostVerificationToHostVerificationDTO(hostVerification,convertCriteria));
	}

}
