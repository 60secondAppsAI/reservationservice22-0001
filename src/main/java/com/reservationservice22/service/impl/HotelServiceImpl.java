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
import com.reservationservice22.dao.HotelDAO;
import com.reservationservice22.domain.Hotel;
import com.reservationservice22.dto.HotelDTO;
import com.reservationservice22.dto.HotelSearchDTO;
import com.reservationservice22.dto.HotelPageDTO;
import com.reservationservice22.dto.HotelConvertCriteriaDTO;
import com.reservationservice22.dto.common.RequestDTO;
import com.reservationservice22.dto.common.ResultDTO;
import com.reservationservice22.service.HotelService;
import com.reservationservice22.util.ControllerUtils;


@Service
public class HotelServiceImpl extends GenericServiceImpl<Hotel, Integer> implements HotelService {

    private final static Logger logger = LoggerFactory.getLogger(HotelServiceImpl.class);

	@Autowired
	HotelDAO hotelDao;

	

	@Override
	public GenericDAO<Hotel, Integer> getDAO() {
		return (GenericDAO<Hotel, Integer>) hotelDao;
	}
	
	public List<Hotel> findAll () {
		List<Hotel> hotels = hotelDao.findAll();
		
		return hotels;	
		
	}

	public ResultDTO addHotel(HotelDTO hotelDTO, RequestDTO requestDTO) {

		Hotel hotel = new Hotel();

		hotel.setHotelId(hotelDTO.getHotelId());

		hotel.setName(hotelDTO.getName());

		hotel.setLocation(hotelDTO.getLocation());

		hotel.setTotalRooms(hotelDTO.getTotalRooms());

		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());
		
		hotel = hotelDao.save(hotel);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<Hotel> getAllHotels(Pageable pageable) {
		return hotelDao.findAll(pageable);
	}

	public Page<Hotel> getAllHotels(Specification<Hotel> spec, Pageable pageable) {
		return hotelDao.findAll(spec, pageable);
	}

	public ResponseEntity<HotelPageDTO> getHotels(HotelSearchDTO hotelSearchDTO) {
	
			Integer hotelId = hotelSearchDTO.getHotelId(); 
 			String name = hotelSearchDTO.getName(); 
 			String location = hotelSearchDTO.getLocation(); 
  			String sortBy = hotelSearchDTO.getSortBy();
			String sortOrder = hotelSearchDTO.getSortOrder();
			String searchQuery = hotelSearchDTO.getSearchQuery();
			Integer page = hotelSearchDTO.getPage();
			Integer size = hotelSearchDTO.getSize();

	        Specification<Hotel> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, hotelId, "hotelId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, name, "name"); 
			
			spec = ControllerUtils.andIfNecessary(spec, location, "location"); 
			
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

             cb.like(cb.lower(root.get("name")), "%" + searchQuery.toLowerCase() + "%") 
             , cb.like(cb.lower(root.get("location")), "%" + searchQuery.toLowerCase() + "%") 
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

		Page<Hotel> hotels = this.getAllHotels(spec, pageable);
		
		//System.out.println(String.valueOf(hotels.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(hotels.getTotalPages()));
		
		List<Hotel> hotelsList = hotels.getContent();
		
		HotelConvertCriteriaDTO convertCriteria = new HotelConvertCriteriaDTO();
		List<HotelDTO> hotelDTOs = this.convertHotelsToHotelDTOs(hotelsList,convertCriteria);
		
		HotelPageDTO hotelPageDTO = new HotelPageDTO();
		hotelPageDTO.setHotels(hotelDTOs);
		hotelPageDTO.setTotalElements(hotels.getTotalElements());
		return ResponseEntity.ok(hotelPageDTO);
	}

	public List<HotelDTO> convertHotelsToHotelDTOs(List<Hotel> hotels, HotelConvertCriteriaDTO convertCriteria) {
		
		List<HotelDTO> hotelDTOs = new ArrayList<HotelDTO>();
		
		for (Hotel hotel : hotels) {
			hotelDTOs.add(convertHotelToHotelDTO(hotel,convertCriteria));
		}
		
		return hotelDTOs;

	}
	
	public HotelDTO convertHotelToHotelDTO(Hotel hotel, HotelConvertCriteriaDTO convertCriteria) {
		
		HotelDTO hotelDTO = new HotelDTO();

		hotelDTO.setHotelId(hotel.getHotelId());

		hotelDTO.setName(hotel.getName());

		hotelDTO.setLocation(hotel.getLocation());

		hotelDTO.setTotalRooms(hotel.getTotalRooms());
		
		return hotelDTO;
	}

	public ResultDTO updateHotel(HotelDTO hotelDTO, RequestDTO requestDTO) {
		
		Hotel hotel = hotelDao.getById(hotelDTO.getHotelId());
		
		hotel.setHotelId(ControllerUtils.setValue(hotel.getHotelId(), hotelDTO.getHotelId()));
		
		hotel.setName(ControllerUtils.setValue(hotel.getName(), hotelDTO.getName()));
		
		hotel.setLocation(ControllerUtils.setValue(hotel.getLocation(), hotelDTO.getLocation()));
		
		hotel.setTotalRooms(ControllerUtils.setValue(hotel.getTotalRooms(), hotelDTO.getTotalRooms()));

        hotel = hotelDao.save(hotel);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public HotelDTO getHotelDTOById(Integer hotelId) {
	
		Hotel hotel = hotelDao.getById(hotelId);
		
		HotelConvertCriteriaDTO convertCriteria = new HotelConvertCriteriaDTO();
		return(this.convertHotelToHotelDTO(hotel,convertCriteria));
	}

}
