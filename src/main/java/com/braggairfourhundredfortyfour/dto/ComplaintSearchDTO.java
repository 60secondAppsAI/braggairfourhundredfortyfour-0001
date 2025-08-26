package com.braggairfourhundredfortyfour.dto;

import java.sql.Timestamp;
import java.time.Year;
import java.sql.Date;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class ComplaintSearchDTO {

	private Integer page = 0;
	private Integer size;
	private String sortBy;
	private String sortOrder;
	private String searchQuery;

	private Integer complaintId;
	
	private Integer bookingId;
	
	private Integer guestId;
	
	private String issueDescription;
	
	private String resolutionStatus;
	
}
