package com.reservationservice22.service;

import java.util.List;
import java.util.Date;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.reservationservice22.domain.Staff;
import com.reservationservice22.dto.StaffDTO;
import com.reservationservice22.dto.StaffSearchDTO;
import com.reservationservice22.dto.StaffPageDTO;
import com.reservationservice22.dto.StaffConvertCriteriaDTO;
import com.reservationservice22.service.GenericService;
import com.reservationservice22.dto.common.RequestDTO;
import com.reservationservice22.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface StaffService extends GenericService<Staff, Integer> {

	List<Staff> findAll();

	ResultDTO addStaff(StaffDTO staffDTO, RequestDTO requestDTO);

	ResultDTO updateStaff(StaffDTO staffDTO, RequestDTO requestDTO);

    Page<Staff> getAllStaffs(Pageable pageable);

    Page<Staff> getAllStaffs(Specification<Staff> spec, Pageable pageable);

	ResponseEntity<StaffPageDTO> getStaffs(StaffSearchDTO staffSearchDTO);
	
	List<StaffDTO> convertStaffsToStaffDTOs(List<Staff> staffs, StaffConvertCriteriaDTO convertCriteria);

	StaffDTO getStaffDTOById(Integer staffId);



	
}
