package com.reservationservice22.service;

import java.util.List;
import java.util.Date;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.reservationservice22.domain.Supplier;
import com.reservationservice22.dto.SupplierDTO;
import com.reservationservice22.dto.SupplierSearchDTO;
import com.reservationservice22.dto.SupplierPageDTO;
import com.reservationservice22.dto.SupplierConvertCriteriaDTO;
import com.reservationservice22.service.GenericService;
import com.reservationservice22.dto.common.RequestDTO;
import com.reservationservice22.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface SupplierService extends GenericService<Supplier, Integer> {

	List<Supplier> findAll();

	ResultDTO addSupplier(SupplierDTO supplierDTO, RequestDTO requestDTO);

	ResultDTO updateSupplier(SupplierDTO supplierDTO, RequestDTO requestDTO);

    Page<Supplier> getAllSuppliers(Pageable pageable);

    Page<Supplier> getAllSuppliers(Specification<Supplier> spec, Pageable pageable);

	ResponseEntity<SupplierPageDTO> getSuppliers(SupplierSearchDTO supplierSearchDTO);
	
	List<SupplierDTO> convertSuppliersToSupplierDTOs(List<Supplier> suppliers, SupplierConvertCriteriaDTO convertCriteria);

	SupplierDTO getSupplierDTOById(Integer supplierId);



	
}
