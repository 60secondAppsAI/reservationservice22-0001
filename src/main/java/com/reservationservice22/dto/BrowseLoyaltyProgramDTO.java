package com.reservationservice22.dto;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class BrowseLoyaltyProgramDTO {

	private Integer ownerId;

	private Integer loyaltyProgramId;

	private Integer loyaltyProgramStatus;
	
	private Integer nextOrPrevious;
}

