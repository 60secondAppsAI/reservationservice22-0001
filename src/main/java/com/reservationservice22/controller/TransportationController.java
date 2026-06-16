package com.reservationservice22.controller;

import java.io.IOException;
import java.text.MessageFormat;
import java.util.List;
import java.util.ArrayList;
import java.time.LocalDate;
import java.time.ZoneId;


import com.reservationservice22.util.Util;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.sql.Timestamp;
import java.util.Date;

import com.reservationservice22.domain.Transportation;
import com.reservationservice22.dto.TransportationDTO;
import com.reservationservice22.dto.TransportationSearchDTO;
import com.reservationservice22.dto.TransportationPageDTO;
import com.reservationservice22.service.TransportationService;
import com.reservationservice22.dto.common.RequestDTO;
import com.reservationservice22.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/transportation")
@RestController
public class TransportationController {

	private final static Logger logger = LoggerFactory.getLogger(TransportationController.class);

	@Autowired
	TransportationService transportationService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<Transportation> getAll() {

		List<Transportation> transportations = transportationService.findAll();
		
		return transportations;	
	}

	@GetMapping(value = "/{transportationId}")
	@ResponseBody
	public TransportationDTO getTransportation(@PathVariable Integer transportationId) {
		
		return (transportationService.getTransportationDTOById(transportationId));
	}

 	@RequestMapping(value = "/addTransportation", method = RequestMethod.POST)
	public ResponseEntity<?> addTransportation(@RequestBody TransportationDTO transportationDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = transportationService.addTransportation(transportationDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/transportations")
	public ResponseEntity<TransportationPageDTO> getTransportations(TransportationSearchDTO transportationSearchDTO) {
 
		return transportationService.getTransportations(transportationSearchDTO);
	}	

	@RequestMapping(value = "/updateTransportation", method = RequestMethod.POST)
	public ResponseEntity<?> updateTransportation(@RequestBody TransportationDTO transportationDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = transportationService.updateTransportation(transportationDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}





}
