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
import com.reservationservice22.dao.CheckOutDAO;
import com.reservationservice22.domain.CheckOut;
import com.reservationservice22.dto.CheckOutDTO;
import com.reservationservice22.dto.CheckOutSearchDTO;
import com.reservationservice22.dto.CheckOutPageDTO;
import com.reservationservice22.dto.CheckOutConvertCriteriaDTO;
import com.reservationservice22.dto.common.RequestDTO;
import com.reservationservice22.dto.common.ResultDTO;
import com.reservationservice22.service.CheckOutService;
import com.reservationservice22.util.ControllerUtils;


@Service
public class CheckOutServiceImpl extends GenericServiceImpl<CheckOut, Integer> implements CheckOutService {

    private final static Logger logger = LoggerFactory.getLogger(CheckOutServiceImpl.class);

	@Autowired
	CheckOutDAO checkOutDao;

	

	@Override
	public GenericDAO<CheckOut, Integer> getDAO() {
		return (GenericDAO<CheckOut, Integer>) checkOutDao;
	}
	
	public List<CheckOut> findAll () {
		List<CheckOut> checkOuts = checkOutDao.findAll();
		
		return checkOuts;	
		
	}

	public ResultDTO addCheckOut(CheckOutDTO checkOutDTO, RequestDTO requestDTO) {

		CheckOut checkOut = new CheckOut();

		checkOut.setCheckOutId(checkOutDTO.getCheckOutId());

		checkOut.setDate(checkOutDTO.getDate());

		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());
		
		checkOut = checkOutDao.save(checkOut);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<CheckOut> getAllCheckOuts(Pageable pageable) {
		return checkOutDao.findAll(pageable);
	}

	public Page<CheckOut> getAllCheckOuts(Specification<CheckOut> spec, Pageable pageable) {
		return checkOutDao.findAll(spec, pageable);
	}

	public ResponseEntity<CheckOutPageDTO> getCheckOuts(CheckOutSearchDTO checkOutSearchDTO) {
	
			Integer checkOutId = checkOutSearchDTO.getCheckOutId(); 
 			Date date = checkOutSearchDTO.getDate();
 			String sortBy = checkOutSearchDTO.getSortBy();
			String sortOrder = checkOutSearchDTO.getSortOrder();
			String searchQuery = checkOutSearchDTO.getSearchQuery();
			Integer page = checkOutSearchDTO.getPage();
			Integer size = checkOutSearchDTO.getSize();

	        Specification<CheckOut> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, checkOutId, "checkOutId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, date, "date");
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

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

		Page<CheckOut> checkOuts = this.getAllCheckOuts(spec, pageable);
		
		//System.out.println(String.valueOf(checkOuts.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(checkOuts.getTotalPages()));
		
		List<CheckOut> checkOutsList = checkOuts.getContent();
		
		CheckOutConvertCriteriaDTO convertCriteria = new CheckOutConvertCriteriaDTO();
		List<CheckOutDTO> checkOutDTOs = this.convertCheckOutsToCheckOutDTOs(checkOutsList,convertCriteria);
		
		CheckOutPageDTO checkOutPageDTO = new CheckOutPageDTO();
		checkOutPageDTO.setCheckOuts(checkOutDTOs);
		checkOutPageDTO.setTotalElements(checkOuts.getTotalElements());
		return ResponseEntity.ok(checkOutPageDTO);
	}

	public List<CheckOutDTO> convertCheckOutsToCheckOutDTOs(List<CheckOut> checkOuts, CheckOutConvertCriteriaDTO convertCriteria) {
		
		List<CheckOutDTO> checkOutDTOs = new ArrayList<CheckOutDTO>();
		
		for (CheckOut checkOut : checkOuts) {
			checkOutDTOs.add(convertCheckOutToCheckOutDTO(checkOut,convertCriteria));
		}
		
		return checkOutDTOs;

	}
	
	public CheckOutDTO convertCheckOutToCheckOutDTO(CheckOut checkOut, CheckOutConvertCriteriaDTO convertCriteria) {
		
		CheckOutDTO checkOutDTO = new CheckOutDTO();

		checkOutDTO.setCheckOutId(checkOut.getCheckOutId());

		checkOutDTO.setDate(checkOut.getDate());
		
		return checkOutDTO;
	}

	public ResultDTO updateCheckOut(CheckOutDTO checkOutDTO, RequestDTO requestDTO) {
		
		CheckOut checkOut = checkOutDao.getById(checkOutDTO.getCheckOutId());
		
		checkOut.setCheckOutId(ControllerUtils.setValue(checkOut.getCheckOutId(), checkOutDTO.getCheckOutId()));
		
		checkOut.setDate(ControllerUtils.setValue(checkOut.getDate(), checkOutDTO.getDate()));

        checkOut = checkOutDao.save(checkOut);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public CheckOutDTO getCheckOutDTOById(Integer checkOutId) {
	
		CheckOut checkOut = checkOutDao.getById(checkOutId);
		
		CheckOutConvertCriteriaDTO convertCriteria = new CheckOutConvertCriteriaDTO();
		return(this.convertCheckOutToCheckOutDTO(checkOut,convertCriteria));
	}

}
