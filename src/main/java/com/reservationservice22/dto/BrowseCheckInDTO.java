package com.reservationservice22.dto;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class BrowseCheckInDTO {

	private Integer ownerId;

	private Integer checkInId;

	private Integer checkInStatus;
	
	private Integer nextOrPrevious;
}

