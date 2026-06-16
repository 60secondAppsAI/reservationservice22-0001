package com.reservationservice22.service;

import java.util.List;
import java.util.Date;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.reservationservice22.domain.Transportation;
import com.reservationservice22.dto.TransportationDTO;
import com.reservationservice22.dto.TransportationSearchDTO;
import com.reservationservice22.dto.TransportationPageDTO;
import com.reservationservice22.dto.TransportationConvertCriteriaDTO;
import com.reservationservice22.service.GenericService;
import com.reservationservice22.dto.common.RequestDTO;
import com.reservationservice22.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface TransportationService extends GenericService<Transportation, Integer> {

	List<Transportation> findAll();

	ResultDTO addTransportation(TransportationDTO transportationDTO, RequestDTO requestDTO);

	ResultDTO updateTransportation(TransportationDTO transportationDTO, RequestDTO requestDTO);

    Page<Transportation> getAllTransportations(Pageable pageable);

    Page<Transportation> getAllTransportations(Specification<Transportation> spec, Pageable pageable);

	ResponseEntity<TransportationPageDTO> getTransportations(TransportationSearchDTO transportationSearchDTO);
	
	List<TransportationDTO> convertTransportationsToTransportationDTOs(List<Transportation> transportations, TransportationConvertCriteriaDTO convertCriteria);

	TransportationDTO getTransportationDTOById(Integer transportationId);



	
}
