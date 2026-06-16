package com.reservationservice22.dto;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class BrowseServiceDTO {

	private Integer ownerId;

	private Integer serviceId;

	private Integer serviceStatus;
	
	private Integer nextOrPrevious;
}

