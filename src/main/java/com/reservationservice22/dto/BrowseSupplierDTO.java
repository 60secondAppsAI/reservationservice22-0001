package com.reservationservice22.dto;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class BrowseSupplierDTO {

	private Integer ownerId;

	private Integer supplierId;

	private Integer supplierStatus;
	
	private Integer nextOrPrevious;
}

