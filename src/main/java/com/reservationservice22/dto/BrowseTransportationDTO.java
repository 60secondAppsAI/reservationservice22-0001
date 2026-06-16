package com.reservationservice22.dto;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class BrowseTransportationDTO {

	private Integer ownerId;

	private Integer transportationId;

	private Integer transportationStatus;
	
	private Integer nextOrPrevious;
}

