package com.reservationservice22.dto;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class BrowseHotelDTO {

	private Integer ownerId;

	private Integer hotelId;

	private Integer hotelStatus;
	
	private Integer nextOrPrevious;
}

