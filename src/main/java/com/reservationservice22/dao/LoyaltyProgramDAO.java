package com.reservationservice22.dao;

import java.util.List;
import java.util.Date;

import com.reservationservice22.dao.GenericDAO;
import com.reservationservice22.domain.LoyaltyProgram;




import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.transaction.annotation.Transactional;

public interface LoyaltyProgramDAO extends GenericDAO<LoyaltyProgram, Integer> {
  
	List<LoyaltyProgram> findAll();
	


}

