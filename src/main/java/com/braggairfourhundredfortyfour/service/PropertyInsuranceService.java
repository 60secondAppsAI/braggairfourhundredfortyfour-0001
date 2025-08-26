package com.braggairfourhundredfortyfour.service;

import java.util.List;
import java.util.Date;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.braggairfourhundredfortyfour.domain.PropertyInsurance;
import com.braggairfourhundredfortyfour.dto.PropertyInsuranceDTO;
import com.braggairfourhundredfortyfour.dto.PropertyInsuranceSearchDTO;
import com.braggairfourhundredfortyfour.dto.PropertyInsurancePageDTO;
import com.braggairfourhundredfortyfour.dto.PropertyInsuranceConvertCriteriaDTO;
import com.braggairfourhundredfortyfour.service.GenericService;
import com.braggairfourhundredfortyfour.dto.common.RequestDTO;
import com.braggairfourhundredfortyfour.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface PropertyInsuranceService extends GenericService<PropertyInsurance, Integer> {

	List<PropertyInsurance> findAll();

	ResultDTO addPropertyInsurance(PropertyInsuranceDTO propertyInsuranceDTO, RequestDTO requestDTO);

	ResultDTO updatePropertyInsurance(PropertyInsuranceDTO propertyInsuranceDTO, RequestDTO requestDTO);

    Page<PropertyInsurance> getAllPropertyInsurances(Pageable pageable);

    Page<PropertyInsurance> getAllPropertyInsurances(Specification<PropertyInsurance> spec, Pageable pageable);

	ResponseEntity<PropertyInsurancePageDTO> getPropertyInsurances(PropertyInsuranceSearchDTO propertyInsuranceSearchDTO);
	
	List<PropertyInsuranceDTO> convertPropertyInsurancesToPropertyInsuranceDTOs(List<PropertyInsurance> propertyInsurances, PropertyInsuranceConvertCriteriaDTO convertCriteria);

	PropertyInsuranceDTO getPropertyInsuranceDTOById(Integer propertyInsuranceId);



	
}
