package com.braggairfourhundredfortyfour.dto;

import java.sql.Timestamp;
import java.time.Year;
import java.sql.Date;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class PropertyInsuranceSearchDTO {

	private Integer page = 0;
	private Integer size;
	private String sortBy;
	private String sortOrder;
	private String searchQuery;

	private Integer propertyInsuranceId;
	
	private Integer propertyId;
	
	private String insuranceProvider;
	
	private String policyNumber;
	
	private double coverageAmount;
	
}
