package com.braggairfourhundredfortyfour.dto;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class BrowsePropertyInsuranceDTO {

	private Integer ownerId;

	private Integer propertyInsuranceId;

	private Integer propertyInsuranceStatus;
	
	private Integer nextOrPrevious;
}

