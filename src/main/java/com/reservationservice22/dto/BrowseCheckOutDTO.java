package com.reservationservice22.dto;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class BrowseCheckOutDTO {

	private Integer ownerId;

	private Integer checkOutId;

	private Integer checkOutStatus;
	
	private Integer nextOrPrevious;
}

