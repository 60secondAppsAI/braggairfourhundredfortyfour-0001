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
import com.braggairfourhundredfortyfour.dao.PropertyLocationDAO;
import com.braggairfourhundredfortyfour.domain.PropertyLocation;
import com.braggairfourhundredfortyfour.dto.PropertyLocationDTO;
import com.braggairfourhundredfortyfour.dto.PropertyLocationSearchDTO;
import com.braggairfourhundredfortyfour.dto.PropertyLocationPageDTO;
import com.braggairfourhundredfortyfour.dto.PropertyLocationConvertCriteriaDTO;
import com.braggairfourhundredfortyfour.dto.common.RequestDTO;
import com.braggairfourhundredfortyfour.dto.common.ResultDTO;
import com.braggairfourhundredfortyfour.service.PropertyLocationService;
import com.braggairfourhundredfortyfour.util.ControllerUtils;


@Service
public class PropertyLocationServiceImpl extends GenericServiceImpl<PropertyLocation, Integer> implements PropertyLocationService {

    private final static Logger logger = LoggerFactory.getLogger(PropertyLocationServiceImpl.class);

	@Autowired
	PropertyLocationDAO propertyLocationDao;

	

	@Override
	public GenericDAO<PropertyLocation, Integer> getDAO() {
		return (GenericDAO<PropertyLocation, Integer>) propertyLocationDao;
	}
	
	public List<PropertyLocation> findAll () {
		List<PropertyLocation> propertyLocations = propertyLocationDao.findAll();
		
		return propertyLocations;	
		
	}

	public ResultDTO addPropertyLocation(PropertyLocationDTO propertyLocationDTO, RequestDTO requestDTO) {

		PropertyLocation propertyLocation = new PropertyLocation();

		propertyLocation.setPropertyLocationId(propertyLocationDTO.getPropertyLocationId());

		propertyLocation.setPropertyId(propertyLocationDTO.getPropertyId());

		propertyLocation.setLocationId(propertyLocationDTO.getLocationId());

		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());
		
		propertyLocation = propertyLocationDao.save(propertyLocation);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<PropertyLocation> getAllPropertyLocations(Pageable pageable) {
		return propertyLocationDao.findAll(pageable);
	}

	public Page<PropertyLocation> getAllPropertyLocations(Specification<PropertyLocation> spec, Pageable pageable) {
		return propertyLocationDao.findAll(spec, pageable);
	}

	public ResponseEntity<PropertyLocationPageDTO> getPropertyLocations(PropertyLocationSearchDTO propertyLocationSearchDTO) {
	
			Integer propertyLocationId = propertyLocationSearchDTO.getPropertyLocationId(); 
 			Integer propertyId = propertyLocationSearchDTO.getPropertyId(); 
 			Integer locationId = propertyLocationSearchDTO.getLocationId(); 
 			String sortBy = propertyLocationSearchDTO.getSortBy();
			String sortOrder = propertyLocationSearchDTO.getSortOrder();
			String searchQuery = propertyLocationSearchDTO.getSearchQuery();
			Integer page = propertyLocationSearchDTO.getPage();
			Integer size = propertyLocationSearchDTO.getSize();

	        Specification<PropertyLocation> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, propertyLocationId, "propertyLocationId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, propertyId, "propertyId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, locationId, "locationId"); 
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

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

		Page<PropertyLocation> propertyLocations = this.getAllPropertyLocations(spec, pageable);
		
		//System.out.println(String.valueOf(propertyLocations.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(propertyLocations.getTotalPages()));
		
		List<PropertyLocation> propertyLocationsList = propertyLocations.getContent();
		
		PropertyLocationConvertCriteriaDTO convertCriteria = new PropertyLocationConvertCriteriaDTO();
		List<PropertyLocationDTO> propertyLocationDTOs = this.convertPropertyLocationsToPropertyLocationDTOs(propertyLocationsList,convertCriteria);
		
		PropertyLocationPageDTO propertyLocationPageDTO = new PropertyLocationPageDTO();
		propertyLocationPageDTO.setPropertyLocations(propertyLocationDTOs);
		propertyLocationPageDTO.setTotalElements(propertyLocations.getTotalElements());
		return ResponseEntity.ok(propertyLocationPageDTO);
	}

	public List<PropertyLocationDTO> convertPropertyLocationsToPropertyLocationDTOs(List<PropertyLocation> propertyLocations, PropertyLocationConvertCriteriaDTO convertCriteria) {
		
		List<PropertyLocationDTO> propertyLocationDTOs = new ArrayList<PropertyLocationDTO>();
		
		for (PropertyLocation propertyLocation : propertyLocations) {
			propertyLocationDTOs.add(convertPropertyLocationToPropertyLocationDTO(propertyLocation,convertCriteria));
		}
		
		return propertyLocationDTOs;

	}
	
	public PropertyLocationDTO convertPropertyLocationToPropertyLocationDTO(PropertyLocation propertyLocation, PropertyLocationConvertCriteriaDTO convertCriteria) {
		
		PropertyLocationDTO propertyLocationDTO = new PropertyLocationDTO();

		propertyLocationDTO.setPropertyLocationId(propertyLocation.getPropertyLocationId());

		propertyLocationDTO.setPropertyId(propertyLocation.getPropertyId());

		propertyLocationDTO.setLocationId(propertyLocation.getLocationId());
		
		return propertyLocationDTO;
	}

	public ResultDTO updatePropertyLocation(PropertyLocationDTO propertyLocationDTO, RequestDTO requestDTO) {
		
		PropertyLocation propertyLocation = propertyLocationDao.getById(propertyLocationDTO.getPropertyLocationId());
		
		propertyLocation.setPropertyLocationId(ControllerUtils.setValue(propertyLocation.getPropertyLocationId(), propertyLocationDTO.getPropertyLocationId()));
		
		propertyLocation.setPropertyId(ControllerUtils.setValue(propertyLocation.getPropertyId(), propertyLocationDTO.getPropertyId()));
		
		propertyLocation.setLocationId(ControllerUtils.setValue(propertyLocation.getLocationId(), propertyLocationDTO.getLocationId()));

        propertyLocation = propertyLocationDao.save(propertyLocation);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public PropertyLocationDTO getPropertyLocationDTOById(Integer propertyLocationId) {
	
		PropertyLocation propertyLocation = propertyLocationDao.getById(propertyLocationId);
		
		PropertyLocationConvertCriteriaDTO convertCriteria = new PropertyLocationConvertCriteriaDTO();
		return(this.convertPropertyLocationToPropertyLocationDTO(propertyLocation,convertCriteria));
	}

}
