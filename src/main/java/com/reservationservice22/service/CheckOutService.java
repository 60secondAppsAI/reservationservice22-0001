package com.reservationservice22.service;

import java.util.List;
import java.util.Date;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.reservationservice22.domain.CheckOut;
import com.reservationservice22.dto.CheckOutDTO;
import com.reservationservice22.dto.CheckOutSearchDTO;
import com.reservationservice22.dto.CheckOutPageDTO;
import com.reservationservice22.dto.CheckOutConvertCriteriaDTO;
import com.reservationservice22.service.GenericService;
import com.reservationservice22.dto.common.RequestDTO;
import com.reservationservice22.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface CheckOutService extends GenericService<CheckOut, Integer> {

	List<CheckOut> findAll();

	ResultDTO addCheckOut(CheckOutDTO checkOutDTO, RequestDTO requestDTO);

	ResultDTO updateCheckOut(CheckOutDTO checkOutDTO, RequestDTO requestDTO);

    Page<CheckOut> getAllCheckOuts(Pageable pageable);

    Page<CheckOut> getAllCheckOuts(Specification<CheckOut> spec, Pageable pageable);

	ResponseEntity<CheckOutPageDTO> getCheckOuts(CheckOutSearchDTO checkOutSearchDTO);
	
	List<CheckOutDTO> convertCheckOutsToCheckOutDTOs(List<CheckOut> checkOuts, CheckOutConvertCriteriaDTO convertCriteria);

	CheckOutDTO getCheckOutDTOById(Integer checkOutId);



	
}
