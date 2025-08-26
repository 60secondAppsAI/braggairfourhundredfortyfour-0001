package com.braggairfourhundredfortyfour.dto;

import java.util.List;
import java.util.Date;
import java.sql.Timestamp;
import java.time.Year;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class PropertyInsuranceDTO {

	private Integer propertyInsuranceId;

	private Integer propertyId;

	private String insuranceProvider;

	private String policyNumber;

	private double coverageAmount;






}
