package com.braggairfourhundredfortyfour.service;

import java.util.List;
import java.util.Date;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.braggairfourhundredfortyfour.domain.RoomPhoto;
import com.braggairfourhundredfortyfour.dto.RoomPhotoDTO;
import com.braggairfourhundredfortyfour.dto.RoomPhotoSearchDTO;
import com.braggairfourhundredfortyfour.dto.RoomPhotoPageDTO;
import com.braggairfourhundredfortyfour.dto.RoomPhotoConvertCriteriaDTO;
import com.braggairfourhundredfortyfour.service.GenericService;
import com.braggairfourhundredfortyfour.dto.common.RequestDTO;
import com.braggairfourhundredfortyfour.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface RoomPhotoService extends GenericService<RoomPhoto, Integer> {

	List<RoomPhoto> findAll();

	ResultDTO addRoomPhoto(RoomPhotoDTO roomPhotoDTO, RequestDTO requestDTO);

	ResultDTO updateRoomPhoto(RoomPhotoDTO roomPhotoDTO, RequestDTO requestDTO);

    Page<RoomPhoto> getAllRoomPhotos(Pageable pageable);

    Page<RoomPhoto> getAllRoomPhotos(Specification<RoomPhoto> spec, Pageable pageable);

	ResponseEntity<RoomPhotoPageDTO> getRoomPhotos(RoomPhotoSearchDTO roomPhotoSearchDTO);
	
	List<RoomPhotoDTO> convertRoomPhotosToRoomPhotoDTOs(List<RoomPhoto> roomPhotos, RoomPhotoConvertCriteriaDTO convertCriteria);

	RoomPhotoDTO getRoomPhotoDTOById(Integer roomPhotoId);



	
}
