package com.reservationservice22.dto;

import java.util.List;
import java.util.Date;
import java.sql.Timestamp;
import java.time.Year;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class ServiceDTO {

	private Integer serviceId;

	private String serviceName;

	private String description;

	private double cost;






}
