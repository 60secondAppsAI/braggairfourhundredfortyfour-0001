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
import com.braggairfourhundredfortyfour.dao.RoomPhotoDAO;
import com.braggairfourhundredfortyfour.domain.RoomPhoto;
import com.braggairfourhundredfortyfour.dto.RoomPhotoDTO;
import com.braggairfourhundredfortyfour.dto.RoomPhotoSearchDTO;
import com.braggairfourhundredfortyfour.dto.RoomPhotoPageDTO;
import com.braggairfourhundredfortyfour.dto.RoomPhotoConvertCriteriaDTO;
import com.braggairfourhundredfortyfour.dto.common.RequestDTO;
import com.braggairfourhundredfortyfour.dto.common.ResultDTO;
import com.braggairfourhundredfortyfour.service.RoomPhotoService;
import com.braggairfourhundredfortyfour.util.ControllerUtils;


@Service
public class RoomPhotoServiceImpl extends GenericServiceImpl<RoomPhoto, Integer> implements RoomPhotoService {

    private final static Logger logger = LoggerFactory.getLogger(RoomPhotoServiceImpl.class);

	@Autowired
	RoomPhotoDAO roomPhotoDao;

	

	@Override
	public GenericDAO<RoomPhoto, Integer> getDAO() {
		return (GenericDAO<RoomPhoto, Integer>) roomPhotoDao;
	}
	
	public List<RoomPhoto> findAll () {
		List<RoomPhoto> roomPhotos = roomPhotoDao.findAll();
		
		return roomPhotos;	
		
	}

	public ResultDTO addRoomPhoto(RoomPhotoDTO roomPhotoDTO, RequestDTO requestDTO) {

		RoomPhoto roomPhoto = new RoomPhoto();

		roomPhoto.setRoomPhotoId(roomPhotoDTO.getRoomPhotoId());

		roomPhoto.setRoomId(roomPhotoDTO.getRoomId());

		roomPhoto.setPhotoUrl(roomPhotoDTO.getPhotoUrl());

		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());
		
		roomPhoto = roomPhotoDao.save(roomPhoto);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<RoomPhoto> getAllRoomPhotos(Pageable pageable) {
		return roomPhotoDao.findAll(pageable);
	}

	public Page<RoomPhoto> getAllRoomPhotos(Specification<RoomPhoto> spec, Pageable pageable) {
		return roomPhotoDao.findAll(spec, pageable);
	}

	public ResponseEntity<RoomPhotoPageDTO> getRoomPhotos(RoomPhotoSearchDTO roomPhotoSearchDTO) {
	
			Integer roomPhotoId = roomPhotoSearchDTO.getRoomPhotoId(); 
 			Integer roomId = roomPhotoSearchDTO.getRoomId(); 
 			String photoUrl = roomPhotoSearchDTO.getPhotoUrl(); 
 			String sortBy = roomPhotoSearchDTO.getSortBy();
			String sortOrder = roomPhotoSearchDTO.getSortOrder();
			String searchQuery = roomPhotoSearchDTO.getSearchQuery();
			Integer page = roomPhotoSearchDTO.getPage();
			Integer size = roomPhotoSearchDTO.getSize();

	        Specification<RoomPhoto> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, roomPhotoId, "roomPhotoId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, roomId, "roomId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, photoUrl, "photoUrl"); 
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

             cb.like(cb.lower(root.get("photoUrl")), "%" + searchQuery.toLowerCase() + "%") 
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

		Page<RoomPhoto> roomPhotos = this.getAllRoomPhotos(spec, pageable);
		
		//System.out.println(String.valueOf(roomPhotos.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(roomPhotos.getTotalPages()));
		
		List<RoomPhoto> roomPhotosList = roomPhotos.getContent();
		
		RoomPhotoConvertCriteriaDTO convertCriteria = new RoomPhotoConvertCriteriaDTO();
		List<RoomPhotoDTO> roomPhotoDTOs = this.convertRoomPhotosToRoomPhotoDTOs(roomPhotosList,convertCriteria);
		
		RoomPhotoPageDTO roomPhotoPageDTO = new RoomPhotoPageDTO();
		roomPhotoPageDTO.setRoomPhotos(roomPhotoDTOs);
		roomPhotoPageDTO.setTotalElements(roomPhotos.getTotalElements());
		return ResponseEntity.ok(roomPhotoPageDTO);
	}

	public List<RoomPhotoDTO> convertRoomPhotosToRoomPhotoDTOs(List<RoomPhoto> roomPhotos, RoomPhotoConvertCriteriaDTO convertCriteria) {
		
		List<RoomPhotoDTO> roomPhotoDTOs = new ArrayList<RoomPhotoDTO>();
		
		for (RoomPhoto roomPhoto : roomPhotos) {
			roomPhotoDTOs.add(convertRoomPhotoToRoomPhotoDTO(roomPhoto,convertCriteria));
		}
		
		return roomPhotoDTOs;

	}
	
	public RoomPhotoDTO convertRoomPhotoToRoomPhotoDTO(RoomPhoto roomPhoto, RoomPhotoConvertCriteriaDTO convertCriteria) {
		
		RoomPhotoDTO roomPhotoDTO = new RoomPhotoDTO();

		roomPhotoDTO.setRoomPhotoId(roomPhoto.getRoomPhotoId());

		roomPhotoDTO.setRoomId(roomPhoto.getRoomId());

		roomPhotoDTO.setPhotoUrl(roomPhoto.getPhotoUrl());
		
		return roomPhotoDTO;
	}

	public ResultDTO updateRoomPhoto(RoomPhotoDTO roomPhotoDTO, RequestDTO requestDTO) {
		
		RoomPhoto roomPhoto = roomPhotoDao.getById(roomPhotoDTO.getRoomPhotoId());
		
		roomPhoto.setRoomPhotoId(ControllerUtils.setValue(roomPhoto.getRoomPhotoId(), roomPhotoDTO.getRoomPhotoId()));
		
		roomPhoto.setRoomId(ControllerUtils.setValue(roomPhoto.getRoomId(), roomPhotoDTO.getRoomId()));
		
		roomPhoto.setPhotoUrl(ControllerUtils.setValue(roomPhoto.getPhotoUrl(), roomPhotoDTO.getPhotoUrl()));

        roomPhoto = roomPhotoDao.save(roomPhoto);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public RoomPhotoDTO getRoomPhotoDTOById(Integer roomPhotoId) {
	
		RoomPhoto roomPhoto = roomPhotoDao.getById(roomPhotoId);
		
		RoomPhotoConvertCriteriaDTO convertCriteria = new RoomPhotoConvertCriteriaDTO();
		return(this.convertRoomPhotoToRoomPhotoDTO(roomPhoto,convertCriteria));
	}

}
