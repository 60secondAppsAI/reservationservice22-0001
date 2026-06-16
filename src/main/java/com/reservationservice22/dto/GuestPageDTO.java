package com.reservationservice22.dto;

import java.util.List;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class GuestPageDTO {

	private Integer page = 0;
	private Long totalElements = 0L;

	private List<GuestDTO> guests;
}





