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
import com.reservationservice22.dao.SupplierDAO;
import com.reservationservice22.domain.Supplier;
import com.reservationservice22.dto.SupplierDTO;
import com.reservationservice22.dto.SupplierSearchDTO;
import com.reservationservice22.dto.SupplierPageDTO;
import com.reservationservice22.dto.SupplierConvertCriteriaDTO;
import com.reservationservice22.dto.common.RequestDTO;
import com.reservationservice22.dto.common.ResultDTO;
import com.reservationservice22.service.SupplierService;
import com.reservationservice22.util.ControllerUtils;


@Service
public class SupplierServiceImpl extends GenericServiceImpl<Supplier, Integer> implements SupplierService {

    private final static Logger logger = LoggerFactory.getLogger(SupplierServiceImpl.class);

	@Autowired
	SupplierDAO supplierDao;

	

	@Override
	public GenericDAO<Supplier, Integer> getDAO() {
		return (GenericDAO<Supplier, Integer>) supplierDao;
	}
	
	public List<Supplier> findAll () {
		List<Supplier> suppliers = supplierDao.findAll();
		
		return suppliers;	
		
	}

	public ResultDTO addSupplier(SupplierDTO supplierDTO, RequestDTO requestDTO) {

		Supplier supplier = new Supplier();

		supplier.setSupplierId(supplierDTO.getSupplierId());

		supplier.setName(supplierDTO.getName());

		supplier.setContactInformation(supplierDTO.getContactInformation());

		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());
		
		supplier = supplierDao.save(supplier);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<Supplier> getAllSuppliers(Pageable pageable) {
		return supplierDao.findAll(pageable);
	}

	public Page<Supplier> getAllSuppliers(Specification<Supplier> spec, Pageable pageable) {
		return supplierDao.findAll(spec, pageable);
	}

	public ResponseEntity<SupplierPageDTO> getSuppliers(SupplierSearchDTO supplierSearchDTO) {
	
			Integer supplierId = supplierSearchDTO.getSupplierId(); 
 			String name = supplierSearchDTO.getName(); 
 			String contactInformation = supplierSearchDTO.getContactInformation(); 
 			String sortBy = supplierSearchDTO.getSortBy();
			String sortOrder = supplierSearchDTO.getSortOrder();
			String searchQuery = supplierSearchDTO.getSearchQuery();
			Integer page = supplierSearchDTO.getPage();
			Integer size = supplierSearchDTO.getSize();

	        Specification<Supplier> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, supplierId, "supplierId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, name, "name"); 
			
			spec = ControllerUtils.andIfNecessary(spec, contactInformation, "contactInformation"); 
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

             cb.like(cb.lower(root.get("name")), "%" + searchQuery.toLowerCase() + "%") 
             , cb.like(cb.lower(root.get("contactInformation")), "%" + searchQuery.toLowerCase() + "%") 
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

		Page<Supplier> suppliers = this.getAllSuppliers(spec, pageable);
		
		//System.out.println(String.valueOf(suppliers.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(suppliers.getTotalPages()));
		
		List<Supplier> suppliersList = suppliers.getContent();
		
		SupplierConvertCriteriaDTO convertCriteria = new SupplierConvertCriteriaDTO();
		List<SupplierDTO> supplierDTOs = this.convertSuppliersToSupplierDTOs(suppliersList,convertCriteria);
		
		SupplierPageDTO supplierPageDTO = new SupplierPageDTO();
		supplierPageDTO.setSuppliers(supplierDTOs);
		supplierPageDTO.setTotalElements(suppliers.getTotalElements());
		return ResponseEntity.ok(supplierPageDTO);
	}

	public List<SupplierDTO> convertSuppliersToSupplierDTOs(List<Supplier> suppliers, SupplierConvertCriteriaDTO convertCriteria) {
		
		List<SupplierDTO> supplierDTOs = new ArrayList<SupplierDTO>();
		
		for (Supplier supplier : suppliers) {
			supplierDTOs.add(convertSupplierToSupplierDTO(supplier,convertCriteria));
		}
		
		return supplierDTOs;

	}
	
	public SupplierDTO convertSupplierToSupplierDTO(Supplier supplier, SupplierConvertCriteriaDTO convertCriteria) {
		
		SupplierDTO supplierDTO = new SupplierDTO();

		supplierDTO.setSupplierId(supplier.getSupplierId());

		supplierDTO.setName(supplier.getName());

		supplierDTO.setContactInformation(supplier.getContactInformation());
		
		return supplierDTO;
	}

	public ResultDTO updateSupplier(SupplierDTO supplierDTO, RequestDTO requestDTO) {
		
		Supplier supplier = supplierDao.getById(supplierDTO.getSupplierId());
		
		supplier.setSupplierId(ControllerUtils.setValue(supplier.getSupplierId(), supplierDTO.getSupplierId()));
		
		supplier.setName(ControllerUtils.setValue(supplier.getName(), supplierDTO.getName()));
		
		supplier.setContactInformation(ControllerUtils.setValue(supplier.getContactInformation(), supplierDTO.getContactInformation()));

        supplier = supplierDao.save(supplier);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public SupplierDTO getSupplierDTOById(Integer supplierId) {
	
		Supplier supplier = supplierDao.getById(supplierId);
		
		SupplierConvertCriteriaDTO convertCriteria = new SupplierConvertCriteriaDTO();
		return(this.convertSupplierToSupplierDTO(supplier,convertCriteria));
	}

}
