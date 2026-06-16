package com.reservationservice22.dto;

import java.util.List;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class SupplierPageDTO {

	private Integer page = 0;
	private Long totalElements = 0L;

	private List<SupplierDTO> suppliers;
}





