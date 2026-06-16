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

import com.reservationservice22.domain.ReservationComment;
import com.reservationservice22.dto.ReservationCommentDTO;
import com.reservationservice22.dto.ReservationCommentSearchDTO;
import com.reservationservice22.dto.ReservationCommentPageDTO;
import com.reservationservice22.service.ReservationCommentService;
import com.reservationservice22.dto.common.RequestDTO;
import com.reservationservice22.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/reservationComment")
@RestController
public class ReservationCommentController {

	private final static Logger logger = LoggerFactory.getLogger(ReservationCommentController.class);

	@Autowired
	ReservationCommentService reservationCommentService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<ReservationComment> getAll() {

		List<ReservationComment> reservationComments = reservationCommentService.findAll();
		
		return reservationComments;	
	}

	@GetMapping(value = "/{reservationCommentId}")
	@ResponseBody
	public ReservationCommentDTO getReservationComment(@PathVariable Integer reservationCommentId) {
		
		return (reservationCommentService.getReservationCommentDTOById(reservationCommentId));
	}

 	@RequestMapping(value = "/addReservationComment", method = RequestMethod.POST)
	public ResponseEntity<?> addReservationComment(@RequestBody ReservationCommentDTO reservationCommentDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = reservationCommentService.addReservationComment(reservationCommentDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/reservationComments")
	public ResponseEntity<ReservationCommentPageDTO> getReservationComments(ReservationCommentSearchDTO reservationCommentSearchDTO) {
 
		return reservationCommentService.getReservationComments(reservationCommentSearchDTO);
	}	

	@RequestMapping(value = "/updateReservationComment", method = RequestMethod.POST)
	public ResponseEntity<?> updateReservationComment(@RequestBody ReservationCommentDTO reservationCommentDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = reservationCommentService.updateReservationComment(reservationCommentDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}





}
