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

import com.reservationservice22.domain.Hotel;
import com.reservationservice22.dto.HotelDTO;
import com.reservationservice22.dto.HotelSearchDTO;
import com.reservationservice22.dto.HotelPageDTO;
import com.reservationservice22.service.HotelService;
import com.reservationservice22.dto.common.RequestDTO;
import com.reservationservice22.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/hotel")
@RestController
public class HotelController {

	private final static Logger logger = LoggerFactory.getLogger(HotelController.class);

	@Autowired
	HotelService hotelService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<Hotel> getAll() {

		List<Hotel> hotels = hotelService.findAll();
		
		return hotels;	
	}

	@GetMapping(value = "/{hotelId}")
	@ResponseBody
	public HotelDTO getHotel(@PathVariable Integer hotelId) {
		
		return (hotelService.getHotelDTOById(hotelId));
	}

 	@RequestMapping(value = "/addHotel", method = RequestMethod.POST)
	public ResponseEntity<?> addHotel(@RequestBody HotelDTO hotelDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = hotelService.addHotel(hotelDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/hotels")
	public ResponseEntity<HotelPageDTO> getHotels(HotelSearchDTO hotelSearchDTO) {
 
		return hotelService.getHotels(hotelSearchDTO);
	}	

	@RequestMapping(value = "/updateHotel", method = RequestMethod.POST)
	public ResponseEntity<?> updateHotel(@RequestBody HotelDTO hotelDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = hotelService.updateHotel(hotelDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}





}
