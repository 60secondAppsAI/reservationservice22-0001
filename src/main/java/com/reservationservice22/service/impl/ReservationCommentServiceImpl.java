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
import com.reservationservice22.dao.ReservationCommentDAO;
import com.reservationservice22.domain.ReservationComment;
import com.reservationservice22.dto.ReservationCommentDTO;
import com.reservationservice22.dto.ReservationCommentSearchDTO;
import com.reservationservice22.dto.ReservationCommentPageDTO;
import com.reservationservice22.dto.ReservationCommentConvertCriteriaDTO;
import com.reservationservice22.dto.common.RequestDTO;
import com.reservationservice22.dto.common.ResultDTO;
import com.reservationservice22.service.ReservationCommentService;
import com.reservationservice22.util.ControllerUtils;


@Service
public class ReservationCommentServiceImpl extends GenericServiceImpl<ReservationComment, Integer> implements ReservationCommentService {

    private final static Logger logger = LoggerFactory.getLogger(ReservationCommentServiceImpl.class);

	@Autowired
	ReservationCommentDAO reservationCommentDao;

	

	@Override
	public GenericDAO<ReservationComment, Integer> getDAO() {
		return (GenericDAO<ReservationComment, Integer>) reservationCommentDao;
	}
	
	public List<ReservationComment> findAll () {
		List<ReservationComment> reservationComments = reservationCommentDao.findAll();
		
		return reservationComments;	
		
	}

	public ResultDTO addReservationComment(ReservationCommentDTO reservationCommentDTO, RequestDTO requestDTO) {

		ReservationComment reservationComment = new ReservationComment();

		reservationComment.setReservationCommentId(reservationCommentDTO.getReservationCommentId());

		reservationComment.setComment(reservationCommentDTO.getComment());

		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());
		
		reservationComment = reservationCommentDao.save(reservationComment);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<ReservationComment> getAllReservationComments(Pageable pageable) {
		return reservationCommentDao.findAll(pageable);
	}

	public Page<ReservationComment> getAllReservationComments(Specification<ReservationComment> spec, Pageable pageable) {
		return reservationCommentDao.findAll(spec, pageable);
	}

	public ResponseEntity<ReservationCommentPageDTO> getReservationComments(ReservationCommentSearchDTO reservationCommentSearchDTO) {
	
			Integer reservationCommentId = reservationCommentSearchDTO.getReservationCommentId(); 
 			String comment = reservationCommentSearchDTO.getComment(); 
 			String sortBy = reservationCommentSearchDTO.getSortBy();
			String sortOrder = reservationCommentSearchDTO.getSortOrder();
			String searchQuery = reservationCommentSearchDTO.getSearchQuery();
			Integer page = reservationCommentSearchDTO.getPage();
			Integer size = reservationCommentSearchDTO.getSize();

	        Specification<ReservationComment> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, reservationCommentId, "reservationCommentId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, comment, "comment"); 
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

             cb.like(cb.lower(root.get("comment")), "%" + searchQuery.toLowerCase() + "%") 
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

		Page<ReservationComment> reservationComments = this.getAllReservationComments(spec, pageable);
		
		//System.out.println(String.valueOf(reservationComments.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(reservationComments.getTotalPages()));
		
		List<ReservationComment> reservationCommentsList = reservationComments.getContent();
		
		ReservationCommentConvertCriteriaDTO convertCriteria = new ReservationCommentConvertCriteriaDTO();
		List<ReservationCommentDTO> reservationCommentDTOs = this.convertReservationCommentsToReservationCommentDTOs(reservationCommentsList,convertCriteria);
		
		ReservationCommentPageDTO reservationCommentPageDTO = new ReservationCommentPageDTO();
		reservationCommentPageDTO.setReservationComments(reservationCommentDTOs);
		reservationCommentPageDTO.setTotalElements(reservationComments.getTotalElements());
		return ResponseEntity.ok(reservationCommentPageDTO);
	}

	public List<ReservationCommentDTO> convertReservationCommentsToReservationCommentDTOs(List<ReservationComment> reservationComments, ReservationCommentConvertCriteriaDTO convertCriteria) {
		
		List<ReservationCommentDTO> reservationCommentDTOs = new ArrayList<ReservationCommentDTO>();
		
		for (ReservationComment reservationComment : reservationComments) {
			reservationCommentDTOs.add(convertReservationCommentToReservationCommentDTO(reservationComment,convertCriteria));
		}
		
		return reservationCommentDTOs;

	}
	
	public ReservationCommentDTO convertReservationCommentToReservationCommentDTO(ReservationComment reservationComment, ReservationCommentConvertCriteriaDTO convertCriteria) {
		
		ReservationCommentDTO reservationCommentDTO = new ReservationCommentDTO();

		reservationCommentDTO.setReservationCommentId(reservationComment.getReservationCommentId());

		reservationCommentDTO.setComment(reservationComment.getComment());
		
		return reservationCommentDTO;
	}

	public ResultDTO updateReservationComment(ReservationCommentDTO reservationCommentDTO, RequestDTO requestDTO) {
		
		ReservationComment reservationComment = reservationCommentDao.getById(reservationCommentDTO.getReservationCommentId());
		
		reservationComment.setReservationCommentId(ControllerUtils.setValue(reservationComment.getReservationCommentId(), reservationCommentDTO.getReservationCommentId()));
		
		reservationComment.setComment(ControllerUtils.setValue(reservationComment.getComment(), reservationCommentDTO.getComment()));

        reservationComment = reservationCommentDao.save(reservationComment);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public ReservationCommentDTO getReservationCommentDTOById(Integer reservationCommentId) {
	
		ReservationComment reservationComment = reservationCommentDao.getById(reservationCommentId);
		
		ReservationCommentConvertCriteriaDTO convertCriteria = new ReservationCommentConvertCriteriaDTO();
		return(this.convertReservationCommentToReservationCommentDTO(reservationComment,convertCriteria));
	}

}
