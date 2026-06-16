package com.reservationservice22.dao;

import java.util.List;
import java.util.Date;

import com.reservationservice22.dao.GenericDAO;
import com.reservationservice22.domain.Transportation;




import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.transaction.annotation.Transactional;

public interface TransportationDAO extends GenericDAO<Transportation, Integer> {
  
	List<Transportation> findAll();
	


}

