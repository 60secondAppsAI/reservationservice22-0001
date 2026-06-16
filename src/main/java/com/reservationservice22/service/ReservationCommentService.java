package com.reservationservice22.service;

import java.util.List;
import java.util.Date;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.reservationservice22.domain.ReservationComment;
import com.reservationservice22.dto.ReservationCommentDTO;
import com.reservationservice22.dto.ReservationCommentSearchDTO;
import com.reservationservice22.dto.ReservationCommentPageDTO;
import com.reservationservice22.dto.ReservationCommentConvertCriteriaDTO;
import com.reservationservice22.service.GenericService;
import com.reservationservice22.dto.common.RequestDTO;
import com.reservationservice22.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface ReservationCommentService extends GenericService<ReservationComment, Integer> {

	List<ReservationComment> findAll();

	ResultDTO addReservationComment(ReservationCommentDTO reservationCommentDTO, RequestDTO requestDTO);

	ResultDTO updateReservationComment(ReservationCommentDTO reservationCommentDTO, RequestDTO requestDTO);

    Page<ReservationComment> getAllReservationComments(Pageable pageable);

    Page<ReservationComment> getAllReservationComments(Specification<ReservationComment> spec, Pageable pageable);

	ResponseEntity<ReservationCommentPageDTO> getReservationComments(ReservationCommentSearchDTO reservationCommentSearchDTO);
	
	List<ReservationCommentDTO> convertReservationCommentsToReservationCommentDTOs(List<ReservationComment> reservationComments, ReservationCommentConvertCriteriaDTO convertCriteria);

	ReservationCommentDTO getReservationCommentDTOById(Integer reservationCommentId);



	
}
