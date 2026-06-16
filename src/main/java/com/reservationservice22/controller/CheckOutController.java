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

import com.reservationservice22.domain.CheckOut;
import com.reservationservice22.dto.CheckOutDTO;
import com.reservationservice22.dto.CheckOutSearchDTO;
import com.reservationservice22.dto.CheckOutPageDTO;
import com.reservationservice22.service.CheckOutService;
import com.reservationservice22.dto.common.RequestDTO;
import com.reservationservice22.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/checkOut")
@RestController
public class CheckOutController {

	private final static Logger logger = LoggerFactory.getLogger(CheckOutController.class);

	@Autowired
	CheckOutService checkOutService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<CheckOut> getAll() {

		List<CheckOut> checkOuts = checkOutService.findAll();
		
		return checkOuts;	
	}

	@GetMapping(value = "/{checkOutId}")
	@ResponseBody
	public CheckOutDTO getCheckOut(@PathVariable Integer checkOutId) {
		
		return (checkOutService.getCheckOutDTOById(checkOutId));
	}

 	@RequestMapping(value = "/addCheckOut", method = RequestMethod.POST)
	public ResponseEntity<?> addCheckOut(@RequestBody CheckOutDTO checkOutDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = checkOutService.addCheckOut(checkOutDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/checkOuts")
	public ResponseEntity<CheckOutPageDTO> getCheckOuts(CheckOutSearchDTO checkOutSearchDTO) {
 
		return checkOutService.getCheckOuts(checkOutSearchDTO);
	}	

	@RequestMapping(value = "/updateCheckOut", method = RequestMethod.POST)
	public ResponseEntity<?> updateCheckOut(@RequestBody CheckOutDTO checkOutDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = checkOutService.updateCheckOut(checkOutDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}





}
