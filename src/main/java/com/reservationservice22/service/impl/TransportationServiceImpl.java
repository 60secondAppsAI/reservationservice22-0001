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
import com.reservationservice22.dao.TransportationDAO;
import com.reservationservice22.domain.Transportation;
import com.reservationservice22.dto.TransportationDTO;
import com.reservationservice22.dto.TransportationSearchDTO;
import com.reservationservice22.dto.TransportationPageDTO;
import com.reservationservice22.dto.TransportationConvertCriteriaDTO;
import com.reservationservice22.dto.common.RequestDTO;
import com.reservationservice22.dto.common.ResultDTO;
import com.reservationservice22.service.TransportationService;
import com.reservationservice22.util.ControllerUtils;


@Service
public class TransportationServiceImpl extends GenericServiceImpl<Transportation, Integer> implements TransportationService {

    private final static Logger logger = LoggerFactory.getLogger(TransportationServiceImpl.class);

	@Autowired
	TransportationDAO transportationDao;

	

	@Override
	public GenericDAO<Transportation, Integer> getDAO() {
		return (GenericDAO<Transportation, Integer>) transportationDao;
	}
	
	public List<Transportation> findAll () {
		List<Transportation> transportations = transportationDao.findAll();
		
		return transportations;	
		
	}

	public ResultDTO addTransportation(TransportationDTO transportationDTO, RequestDTO requestDTO) {

		Transportation transportation = new Transportation();

		transportation.setTransportationId(transportationDTO.getTransportationId());

		transportation.setMode(transportationDTO.getMode());

		transportation.setCost(transportationDTO.getCost());

		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());
		
		transportation = transportationDao.save(transportation);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<Transportation> getAllTransportations(Pageable pageable) {
		return transportationDao.findAll(pageable);
	}

	public Page<Transportation> getAllTransportations(Specification<Transportation> spec, Pageable pageable) {
		return transportationDao.findAll(spec, pageable);
	}

	public ResponseEntity<TransportationPageDTO> getTransportations(TransportationSearchDTO transportationSearchDTO) {
	
			Integer transportationId = transportationSearchDTO.getTransportationId(); 
 			String mode = transportationSearchDTO.getMode(); 
  			String sortBy = transportationSearchDTO.getSortBy();
			String sortOrder = transportationSearchDTO.getSortOrder();
			String searchQuery = transportationSearchDTO.getSearchQuery();
			Integer page = transportationSearchDTO.getPage();
			Integer size = transportationSearchDTO.getSize();

	        Specification<Transportation> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, transportationId, "transportationId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, mode, "mode"); 
			
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

             cb.like(cb.lower(root.get("mode")), "%" + searchQuery.toLowerCase() + "%") 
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

		Page<Transportation> transportations = this.getAllTransportations(spec, pageable);
		
		//System.out.println(String.valueOf(transportations.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(transportations.getTotalPages()));
		
		List<Transportation> transportationsList = transportations.getContent();
		
		TransportationConvertCriteriaDTO convertCriteria = new TransportationConvertCriteriaDTO();
		List<TransportationDTO> transportationDTOs = this.convertTransportationsToTransportationDTOs(transportationsList,convertCriteria);
		
		TransportationPageDTO transportationPageDTO = new TransportationPageDTO();
		transportationPageDTO.setTransportations(transportationDTOs);
		transportationPageDTO.setTotalElements(transportations.getTotalElements());
		return ResponseEntity.ok(transportationPageDTO);
	}

	public List<TransportationDTO> convertTransportationsToTransportationDTOs(List<Transportation> transportations, TransportationConvertCriteriaDTO convertCriteria) {
		
		List<TransportationDTO> transportationDTOs = new ArrayList<TransportationDTO>();
		
		for (Transportation transportation : transportations) {
			transportationDTOs.add(convertTransportationToTransportationDTO(transportation,convertCriteria));
		}
		
		return transportationDTOs;

	}
	
	public TransportationDTO convertTransportationToTransportationDTO(Transportation transportation, TransportationConvertCriteriaDTO convertCriteria) {
		
		TransportationDTO transportationDTO = new TransportationDTO();

		transportationDTO.setTransportationId(transportation.getTransportationId());

		transportationDTO.setMode(transportation.getMode());

		transportationDTO.setCost(transportation.getCost());
		
		return transportationDTO;
	}

	public ResultDTO updateTransportation(TransportationDTO transportationDTO, RequestDTO requestDTO) {
		
		Transportation transportation = transportationDao.getById(transportationDTO.getTransportationId());
		
		transportation.setTransportationId(ControllerUtils.setValue(transportation.getTransportationId(), transportationDTO.getTransportationId()));
		
		transportation.setMode(ControllerUtils.setValue(transportation.getMode(), transportationDTO.getMode()));
		
		transportation.setCost(ControllerUtils.setValue(transportation.getCost(), transportationDTO.getCost()));

        transportation = transportationDao.save(transportation);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public TransportationDTO getTransportationDTOById(Integer transportationId) {
	
		Transportation transportation = transportationDao.getById(transportationId);
		
		TransportationConvertCriteriaDTO convertCriteria = new TransportationConvertCriteriaDTO();
		return(this.convertTransportationToTransportationDTO(transportation,convertCriteria));
	}

}
