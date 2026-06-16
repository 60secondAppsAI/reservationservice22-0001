package com.reservationservice22.service;

import java.util.List;
import java.util.Date;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.reservationservice22.domain.Hotel;
import com.reservationservice22.dto.HotelDTO;
import com.reservationservice22.dto.HotelSearchDTO;
import com.reservationservice22.dto.HotelPageDTO;
import com.reservationservice22.dto.HotelConvertCriteriaDTO;
import com.reservationservice22.service.GenericService;
import com.reservationservice22.dto.common.RequestDTO;
import com.reservationservice22.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface HotelService extends GenericService<Hotel, Integer> {

	List<Hotel> findAll();

	ResultDTO addHotel(HotelDTO hotelDTO, RequestDTO requestDTO);

	ResultDTO updateHotel(HotelDTO hotelDTO, RequestDTO requestDTO);

    Page<Hotel> getAllHotels(Pageable pageable);

    Page<Hotel> getAllHotels(Specification<Hotel> spec, Pageable pageable);

	ResponseEntity<HotelPageDTO> getHotels(HotelSearchDTO hotelSearchDTO);
	
	List<HotelDTO> convertHotelsToHotelDTOs(List<Hotel> hotels, HotelConvertCriteriaDTO convertCriteria);

	HotelDTO getHotelDTOById(Integer hotelId);



	
}
