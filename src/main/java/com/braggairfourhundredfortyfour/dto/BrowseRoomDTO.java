package com.braggairfourhundredfortyfour.dto;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class BrowseRoomDTO {

	private Integer ownerId;

	private Integer roomId;

	private Integer roomStatus;
	
	private Integer nextOrPrevious;
}

