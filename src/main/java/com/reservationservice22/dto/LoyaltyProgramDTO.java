package com.reservationservice22.dto;

import java.util.List;
import java.util.Date;
import java.sql.Timestamp;
import java.time.Year;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class LoyaltyProgramDTO {

	private Integer loyaltyProgramId;

	private String programName;

	private double discountRate;

	private int memberPoints;






}
