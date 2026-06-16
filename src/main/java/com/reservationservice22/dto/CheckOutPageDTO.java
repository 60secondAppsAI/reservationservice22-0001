package com.reservationservice22.dto;

import java.util.List;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class CheckOutPageDTO {

	private Integer page = 0;
	private Long totalElements = 0L;

	private List<CheckOutDTO> checkOuts;
}





