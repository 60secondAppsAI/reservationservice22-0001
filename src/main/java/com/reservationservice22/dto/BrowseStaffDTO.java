package com.reservationservice22.dto;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class BrowseStaffDTO {

	private Integer ownerId;

	private Integer staffId;

	private Integer staffStatus;
	
	private Integer nextOrPrevious;
}

