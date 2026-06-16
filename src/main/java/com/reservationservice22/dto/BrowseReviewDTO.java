package com.reservationservice22.dto;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class BrowseReviewDTO {

	private Integer ownerId;

	private Integer reviewId;

	private Integer reviewStatus;
	
	private Integer nextOrPrevious;
}

