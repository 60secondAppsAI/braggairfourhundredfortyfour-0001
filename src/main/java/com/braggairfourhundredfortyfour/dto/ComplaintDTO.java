package com.braggairfourhundredfortyfour.dto;

import java.util.List;
import java.util.Date;
import java.sql.Timestamp;
import java.time.Year;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class ComplaintDTO {

	private Integer complaintId;

	private Integer bookingId;

	private Integer guestId;

	private String issueDescription;

	private String resolutionStatus;






}
