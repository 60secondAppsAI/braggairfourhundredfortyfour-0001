package com.braggairfourhundredfortyfour.dto;

import java.util.List;
import java.util.Date;
import java.sql.Timestamp;
import java.time.Year;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class RoomDTO {

	private Integer roomId;

	private Integer propertyId;

	private String roomType;

	private double pricePerNight;

	private String availabilityStatus;






}
