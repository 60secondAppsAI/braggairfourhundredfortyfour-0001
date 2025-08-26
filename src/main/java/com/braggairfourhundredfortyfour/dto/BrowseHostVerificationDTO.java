package com.braggairfourhundredfortyfour.dto;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class BrowseHostVerificationDTO {

	private Integer ownerId;

	private Integer hostVerificationId;

	private Integer hostVerificationStatus;
	
	private Integer nextOrPrevious;
}

