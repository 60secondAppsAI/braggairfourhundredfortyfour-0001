package com.braggairfourhundredfortyfour.dto;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class BrowsePropertyLocationDTO {

	private Integer ownerId;

	private Integer propertyLocationId;

	private Integer propertyLocationStatus;
	
	private Integer nextOrPrevious;
}

