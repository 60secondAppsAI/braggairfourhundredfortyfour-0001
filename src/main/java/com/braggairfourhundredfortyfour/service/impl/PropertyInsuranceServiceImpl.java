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
import com.braggairfourhundredfortyfour.dao.PropertyInsuranceDAO;
import com.braggairfourhundredfortyfour.domain.PropertyInsurance;
import com.braggairfourhundredfortyfour.dto.PropertyInsuranceDTO;
import com.braggairfourhundredfortyfour.dto.PropertyInsuranceSearchDTO;
import com.braggairfourhundredfortyfour.dto.PropertyInsurancePageDTO;
import com.braggairfourhundredfortyfour.dto.PropertyInsuranceConvertCriteriaDTO;
import com.braggairfourhundredfortyfour.dto.common.RequestDTO;
import com.braggairfourhundredfortyfour.dto.common.ResultDTO;
import com.braggairfourhundredfortyfour.service.PropertyInsuranceService;
import com.braggairfourhundredfortyfour.util.ControllerUtils;


@Service
public class PropertyInsuranceServiceImpl extends GenericServiceImpl<PropertyInsurance, Integer> implements PropertyInsuranceService {

    private final static Logger logger = LoggerFactory.getLogger(PropertyInsuranceServiceImpl.class);

	@Autowired
	PropertyInsuranceDAO propertyInsuranceDao;

	

	@Override
	public GenericDAO<PropertyInsurance, Integer> getDAO() {
		return (GenericDAO<PropertyInsurance, Integer>) propertyInsuranceDao;
	}
	
	public List<PropertyInsurance> findAll () {
		List<PropertyInsurance> propertyInsurances = propertyInsuranceDao.findAll();
		
		return propertyInsurances;	
		
	}

	public ResultDTO addPropertyInsurance(PropertyInsuranceDTO propertyInsuranceDTO, RequestDTO requestDTO) {

		PropertyInsurance propertyInsurance = new PropertyInsurance();

		propertyInsurance.setPropertyInsuranceId(propertyInsuranceDTO.getPropertyInsuranceId());

		propertyInsurance.setPropertyId(propertyInsuranceDTO.getPropertyId());

		propertyInsurance.setInsuranceProvider(propertyInsuranceDTO.getInsuranceProvider());

		propertyInsurance.setPolicyNumber(propertyInsuranceDTO.getPolicyNumber());

		propertyInsurance.setCoverageAmount(propertyInsuranceDTO.getCoverageAmount());

		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());
		
		propertyInsurance = propertyInsuranceDao.save(propertyInsurance);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<PropertyInsurance> getAllPropertyInsurances(Pageable pageable) {
		return propertyInsuranceDao.findAll(pageable);
	}

	public Page<PropertyInsurance> getAllPropertyInsurances(Specification<PropertyInsurance> spec, Pageable pageable) {
		return propertyInsuranceDao.findAll(spec, pageable);
	}

	public ResponseEntity<PropertyInsurancePageDTO> getPropertyInsurances(PropertyInsuranceSearchDTO propertyInsuranceSearchDTO) {
	
			Integer propertyInsuranceId = propertyInsuranceSearchDTO.getPropertyInsuranceId(); 
 			Integer propertyId = propertyInsuranceSearchDTO.getPropertyId(); 
 			String insuranceProvider = propertyInsuranceSearchDTO.getInsuranceProvider(); 
 			String policyNumber = propertyInsuranceSearchDTO.getPolicyNumber(); 
  			String sortBy = propertyInsuranceSearchDTO.getSortBy();
			String sortOrder = propertyInsuranceSearchDTO.getSortOrder();
			String searchQuery = propertyInsuranceSearchDTO.getSearchQuery();
			Integer page = propertyInsuranceSearchDTO.getPage();
			Integer size = propertyInsuranceSearchDTO.getSize();

	        Specification<PropertyInsurance> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, propertyInsuranceId, "propertyInsuranceId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, propertyId, "propertyId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, insuranceProvider, "insuranceProvider"); 
			
			spec = ControllerUtils.andIfNecessary(spec, policyNumber, "policyNumber"); 
			
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

             cb.like(cb.lower(root.get("insuranceProvider")), "%" + searchQuery.toLowerCase() + "%") 
             , cb.like(cb.lower(root.get("policyNumber")), "%" + searchQuery.toLowerCase() + "%") 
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

		Page<PropertyInsurance> propertyInsurances = this.getAllPropertyInsurances(spec, pageable);
		
		//System.out.println(String.valueOf(propertyInsurances.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(propertyInsurances.getTotalPages()));
		
		List<PropertyInsurance> propertyInsurancesList = propertyInsurances.getContent();
		
		PropertyInsuranceConvertCriteriaDTO convertCriteria = new PropertyInsuranceConvertCriteriaDTO();
		List<PropertyInsuranceDTO> propertyInsuranceDTOs = this.convertPropertyInsurancesToPropertyInsuranceDTOs(propertyInsurancesList,convertCriteria);
		
		PropertyInsurancePageDTO propertyInsurancePageDTO = new PropertyInsurancePageDTO();
		propertyInsurancePageDTO.setPropertyInsurances(propertyInsuranceDTOs);
		propertyInsurancePageDTO.setTotalElements(propertyInsurances.getTotalElements());
		return ResponseEntity.ok(propertyInsurancePageDTO);
	}

	public List<PropertyInsuranceDTO> convertPropertyInsurancesToPropertyInsuranceDTOs(List<PropertyInsurance> propertyInsurances, PropertyInsuranceConvertCriteriaDTO convertCriteria) {
		
		List<PropertyInsuranceDTO> propertyInsuranceDTOs = new ArrayList<PropertyInsuranceDTO>();
		
		for (PropertyInsurance propertyInsurance : propertyInsurances) {
			propertyInsuranceDTOs.add(convertPropertyInsuranceToPropertyInsuranceDTO(propertyInsurance,convertCriteria));
		}
		
		return propertyInsuranceDTOs;

	}
	
	public PropertyInsuranceDTO convertPropertyInsuranceToPropertyInsuranceDTO(PropertyInsurance propertyInsurance, PropertyInsuranceConvertCriteriaDTO convertCriteria) {
		
		PropertyInsuranceDTO propertyInsuranceDTO = new PropertyInsuranceDTO();

		propertyInsuranceDTO.setPropertyInsuranceId(propertyInsurance.getPropertyInsuranceId());

		propertyInsuranceDTO.setPropertyId(propertyInsurance.getPropertyId());

		propertyInsuranceDTO.setInsuranceProvider(propertyInsurance.getInsuranceProvider());

		propertyInsuranceDTO.setPolicyNumber(propertyInsurance.getPolicyNumber());

		propertyInsuranceDTO.setCoverageAmount(propertyInsurance.getCoverageAmount());
		
		return propertyInsuranceDTO;
	}

	public ResultDTO updatePropertyInsurance(PropertyInsuranceDTO propertyInsuranceDTO, RequestDTO requestDTO) {
		
		PropertyInsurance propertyInsurance = propertyInsuranceDao.getById(propertyInsuranceDTO.getPropertyInsuranceId());
		
		propertyInsurance.setPropertyInsuranceId(ControllerUtils.setValue(propertyInsurance.getPropertyInsuranceId(), propertyInsuranceDTO.getPropertyInsuranceId()));
		
		propertyInsurance.setPropertyId(ControllerUtils.setValue(propertyInsurance.getPropertyId(), propertyInsuranceDTO.getPropertyId()));
		
		propertyInsurance.setInsuranceProvider(ControllerUtils.setValue(propertyInsurance.getInsuranceProvider(), propertyInsuranceDTO.getInsuranceProvider()));
		
		propertyInsurance.setPolicyNumber(ControllerUtils.setValue(propertyInsurance.getPolicyNumber(), propertyInsuranceDTO.getPolicyNumber()));
		
		propertyInsurance.setCoverageAmount(ControllerUtils.setValue(propertyInsurance.getCoverageAmount(), propertyInsuranceDTO.getCoverageAmount()));

        propertyInsurance = propertyInsuranceDao.save(propertyInsurance);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public PropertyInsuranceDTO getPropertyInsuranceDTOById(Integer propertyInsuranceId) {
	
		PropertyInsurance propertyInsurance = propertyInsuranceDao.getById(propertyInsuranceId);
		
		PropertyInsuranceConvertCriteriaDTO convertCriteria = new PropertyInsuranceConvertCriteriaDTO();
		return(this.convertPropertyInsuranceToPropertyInsuranceDTO(propertyInsurance,convertCriteria));
	}

}
