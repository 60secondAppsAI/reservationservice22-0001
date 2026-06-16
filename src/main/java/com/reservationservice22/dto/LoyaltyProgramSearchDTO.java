package com.reservationservice22.dto;

import java.sql.Timestamp;
import java.time.Year;
import java.sql.Date;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class LoyaltyProgramSearchDTO {

	private Integer page = 0;
	private Integer size;
	private String sortBy;
	private String sortOrder;
	private String searchQuery;

	private Integer loyaltyProgramId;
	
	private String programName;
	
	private double discountRate;
	
	private int memberPoints;
	
}
