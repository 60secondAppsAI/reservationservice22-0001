package com.reservationservice22.dto;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class BrowseCustomerDTO {

	private Integer ownerId;

	private Integer customerId;

	private Integer customerStatus;
	
	private Integer nextOrPrevious;
}

