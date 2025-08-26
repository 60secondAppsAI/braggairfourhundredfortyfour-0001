package com.braggairfourhundredfortyfour.dto;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class BrowseRoomPhotoDTO {

	private Integer ownerId;

	private Integer roomPhotoId;

	private Integer roomPhotoStatus;
	
	private Integer nextOrPrevious;
}

