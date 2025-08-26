package com.braggairfourhundredfortyfour.dto;

import java.util.List;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class RoomPhotoPageDTO {

	private Integer page = 0;
	private Long totalElements = 0L;

	private List<RoomPhotoDTO> roomPhotos;
}





