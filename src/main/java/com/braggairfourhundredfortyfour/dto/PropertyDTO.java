package com.braggairfourhundredfortyfour.dto;

import java.util.List;
import java.util.Date;
import java.sql.Timestamp;
import java.time.Year;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class PropertyDTO {

	private Integer propertyId;

	private Integer hostId;

	private String address;

	private String city;

	private String state;

	private String country;

	private String propertyType;






}
