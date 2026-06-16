package com.reservationservice22.service.impl;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;
import com.reservationservice22.dao.GenericDAO;
import com.reservationservice22.service.GenericService;
import com.reservationservice22.service.impl.GenericServiceImpl;
import com.reservationservice22.dao.FacilityDAO;
import com.reservationservice22.domain.Facility;
import com.reservationservice22.dto.FacilityDTO;
import com.reservationservice22.dto.FacilitySearchDTO;
import com.reservationservice22.dto.FacilityPageDTO;
import com.reservationservice22.dto.FacilityConvertCriteriaDTO;
import com.reservationservice22.dto.common.RequestDTO;
import com.reservationservice22.dto.common.ResultDTO;
import com.reservationservice22.service.FacilityService;
import com.reservationservice22.util.ControllerUtils;


@Service
public class FacilityServiceImpl extends GenericServiceImpl<Facility, Integer> implements FacilityService {

    private final static Logger logger = LoggerFactory.getLogger(FacilityServiceImpl.class);

	@Autowired
	FacilityDAO facilityDao;

	

	@Override
	public GenericDAO<Facility, Integer> getDAO() {
		return (GenericDAO<Facility, Integer>) facilityDao;
	}
	
	public List<Facility> findAll () {
		List<Facility> facilitys = facilityDao.findAll();
		
		return facilitys;	
		
	}

	public ResultDTO addFacility(FacilityDTO facilityDTO, RequestDTO requestDTO) {

		Facility facility = new Facility();

		facility.setFacilityId(facilityDTO.getFacilityId());

		facility.setName(facilityDTO.getName());

		facility.setDescription(facilityDTO.getDescription());

		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());
		
		facility = facilityDao.save(facility);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<Facility> getAllFacilitys(Pageable pageable) {
		return facilityDao.findAll(pageable);
	}

	public Page<Facility> getAllFacilitys(Specification<Facility> spec, Pageable pageable) {
		return facilityDao.findAll(spec, pageable);
	}

	public ResponseEntity<FacilityPageDTO> getFacilitys(FacilitySearchDTO facilitySearchDTO) {
	
			Integer facilityId = facilitySearchDTO.getFacilityId(); 
 			String name = facilitySearchDTO.getName(); 
 			String description = facilitySearchDTO.getDescription(); 
 			String sortBy = facilitySearchDTO.getSortBy();
			String sortOrder = facilitySearchDTO.getSortOrder();
			String searchQuery = facilitySearchDTO.getSearchQuery();
			Integer page = facilitySearchDTO.getPage();
			Integer size = facilitySearchDTO.getSize();

	        Specification<Facility> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, facilityId, "facilityId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, name, "name"); 
			
			spec = ControllerUtils.andIfNecessary(spec, description, "description"); 
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

             cb.like(cb.lower(root.get("name")), "%" + searchQuery.toLowerCase() + "%") 
             , cb.like(cb.lower(root.get("description")), "%" + searchQuery.toLowerCase() + "%") 
		));}
		
		Sort sort = Sort.unsorted();
		if (sortBy != null && !sortBy.isEmpty() && sortOrder != null && !sortOrder.isEmpty()) {
			if (sortOrder.equalsIgnoreCase("asc")) {
				sort = Sort.by(sortBy).ascending();
			} else if (sortOrder.equalsIgnoreCase("desc")) {
				sort = Sort.by(sortBy).descending();
			}
		}
		Pageable pageable = PageRequest.of(page, size, sort);

		Page<Facility> facilitys = this.getAllFacilitys(spec, pageable);
		
		//System.out.println(String.valueOf(facilitys.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(facilitys.getTotalPages()));
		
		List<Facility> facilitysList = facilitys.getContent();
		
		FacilityConvertCriteriaDTO convertCriteria = new FacilityConvertCriteriaDTO();
		List<FacilityDTO> facilityDTOs = this.convertFacilitysToFacilityDTOs(facilitysList,convertCriteria);
		
		FacilityPageDTO facilityPageDTO = new FacilityPageDTO();
		facilityPageDTO.setFacilitys(facilityDTOs);
		facilityPageDTO.setTotalElements(facilitys.getTotalElements());
		return ResponseEntity.ok(facilityPageDTO);
	}

	public List<FacilityDTO> convertFacilitysToFacilityDTOs(List<Facility> facilitys, FacilityConvertCriteriaDTO convertCriteria) {
		
		List<FacilityDTO> facilityDTOs = new ArrayList<FacilityDTO>();
		
		for (Facility facility : facilitys) {
			facilityDTOs.add(convertFacilityToFacilityDTO(facility,convertCriteria));
		}
		
		return facilityDTOs;

	}
	
	public FacilityDTO convertFacilityToFacilityDTO(Facility facility, FacilityConvertCriteriaDTO convertCriteria) {
		
		FacilityDTO facilityDTO = new FacilityDTO();

		facilityDTO.setFacilityId(facility.getFacilityId());

		facilityDTO.setName(facility.getName());

		facilityDTO.setDescription(facility.getDescription());
		
		return facilityDTO;
	}

	public ResultDTO updateFacility(FacilityDTO facilityDTO, RequestDTO requestDTO) {
		
		Facility facility = facilityDao.getById(facilityDTO.getFacilityId());
		
		facility.setFacilityId(ControllerUtils.setValue(facility.getFacilityId(), facilityDTO.getFacilityId()));
		
		facility.setName(ControllerUtils.setValue(facility.getName(), facilityDTO.getName()));
		
		facility.setDescription(ControllerUtils.setValue(facility.getDescription(), facilityDTO.getDescription()));

        facility = facilityDao.save(facility);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public FacilityDTO getFacilityDTOById(Integer facilityId) {
	
		Facility facility = facilityDao.getById(facilityId);
		
		FacilityConvertCriteriaDTO convertCriteria = new FacilityConvertCriteriaDTO();
		return(this.convertFacilityToFacilityDTO(facility,convertCriteria));
	}

}
