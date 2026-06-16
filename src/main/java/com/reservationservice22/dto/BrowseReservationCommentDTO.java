package com.reservationservice22.dto;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class BrowseReservationCommentDTO {

	private Integer ownerId;

	private Integer reservationCommentId;

	private Integer reservationCommentStatus;
	
	private Integer nextOrPrevious;
}

