package com.braggairfourhundredfortyfour.service;

import java.util.List;
import java.util.Date;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.braggairfourhundredfortyfour.domain.PropertyLocation;
import com.braggairfourhundredfortyfour.dto.PropertyLocationDTO;
import com.braggairfourhundredfortyfour.dto.PropertyLocationSearchDTO;
import com.braggairfourhundredfortyfour.dto.PropertyLocationPageDTO;
import com.braggairfourhundredfortyfour.dto.PropertyLocationConvertCriteriaDTO;
import com.braggairfourhundredfortyfour.service.GenericService;
import com.braggairfourhundredfortyfour.dto.common.RequestDTO;
import com.braggairfourhundredfortyfour.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface PropertyLocationService extends GenericService<PropertyLocation, Integer> {

	List<PropertyLocation> findAll();

	ResultDTO addPropertyLocation(PropertyLocationDTO propertyLocationDTO, RequestDTO requestDTO);

	ResultDTO updatePropertyLocation(PropertyLocationDTO propertyLocationDTO, RequestDTO requestDTO);

    Page<PropertyLocation> getAllPropertyLocations(Pageable pageable);

    Page<PropertyLocation> getAllPropertyLocations(Specification<PropertyLocation> spec, Pageable pageable);

	ResponseEntity<PropertyLocationPageDTO> getPropertyLocations(PropertyLocationSearchDTO propertyLocationSearchDTO);
	
	List<PropertyLocationDTO> convertPropertyLocationsToPropertyLocationDTOs(List<PropertyLocation> propertyLocations, PropertyLocationConvertCriteriaDTO convertCriteria);

	PropertyLocationDTO getPropertyLocationDTOById(Integer propertyLocationId);



	
}
