package com.reservationservice22.service;

import java.util.List;
import java.util.Date;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.reservationservice22.domain.Facility;
import com.reservationservice22.dto.FacilityDTO;
import com.reservationservice22.dto.FacilitySearchDTO;
import com.reservationservice22.dto.FacilityPageDTO;
import com.reservationservice22.dto.FacilityConvertCriteriaDTO;
import com.reservationservice22.service.GenericService;
import com.reservationservice22.dto.common.RequestDTO;
import com.reservationservice22.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface FacilityService extends GenericService<Facility, Integer> {

	List<Facility> findAll();

	ResultDTO addFacility(FacilityDTO facilityDTO, RequestDTO requestDTO);

	ResultDTO updateFacility(FacilityDTO facilityDTO, RequestDTO requestDTO);

    Page<Facility> getAllFacilitys(Pageable pageable);

    Page<Facility> getAllFacilitys(Specification<Facility> spec, Pageable pageable);

	ResponseEntity<FacilityPageDTO> getFacilitys(FacilitySearchDTO facilitySearchDTO);
	
	List<FacilityDTO> convertFacilitysToFacilityDTOs(List<Facility> facilitys, FacilityConvertCriteriaDTO convertCriteria);

	FacilityDTO getFacilityDTOById(Integer facilityId);



	
}
