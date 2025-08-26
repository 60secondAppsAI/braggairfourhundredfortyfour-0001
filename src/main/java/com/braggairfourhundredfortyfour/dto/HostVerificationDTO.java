package com.braggairfourhundredfortyfour.dto;

import java.util.List;
import java.util.Date;
import java.sql.Timestamp;
import java.time.Year;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class HostVerificationDTO {

	private Integer hostVerificationId;

	private Integer hostId;

	private String verificationType;

	private String isVerified;






}
