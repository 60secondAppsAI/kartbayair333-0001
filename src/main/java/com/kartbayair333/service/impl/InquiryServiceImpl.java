package com.kartbayair333.service.impl;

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



import com.kartbayair333.dao.GenericDAO;
import com.kartbayair333.service.GenericService;
import com.kartbayair333.service.impl.GenericServiceImpl;
import com.kartbayair333.dao.InquiryDAO;
import com.kartbayair333.domain.Inquiry;
import com.kartbayair333.dto.InquiryDTO;
import com.kartbayair333.dto.InquirySearchDTO;
import com.kartbayair333.dto.InquiryPageDTO;
import com.kartbayair333.dto.InquiryConvertCriteriaDTO;
import com.kartbayair333.dto.common.RequestDTO;
import com.kartbayair333.dto.common.ResultDTO;
import com.kartbayair333.service.InquiryService;
import com.kartbayair333.util.ControllerUtils;





@Service
public class InquiryServiceImpl extends GenericServiceImpl<Inquiry, Integer> implements InquiryService {

    private final static Logger logger = LoggerFactory.getLogger(InquiryServiceImpl.class);

	@Autowired
	InquiryDAO inquiryDao;

	


	@Override
	public GenericDAO<Inquiry, Integer> getDAO() {
		return (GenericDAO<Inquiry, Integer>) inquiryDao;
	}
	
	public List<Inquiry> findAll () {
		List<Inquiry> inquirys = inquiryDao.findAll();
		
		return inquirys;	
		
	}

	public ResultDTO addInquiry(InquiryDTO inquiryDTO, RequestDTO requestDTO) {

		Inquiry inquiry = new Inquiry();

		inquiry.setInquiryId(inquiryDTO.getInquiryId());


		inquiry.setMessage(inquiryDTO.getMessage());


		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());

		inquiry = inquiryDao.save(inquiry);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<Inquiry> getAllInquirys(Pageable pageable) {
		return inquiryDao.findAll(pageable);
	}

	public Page<Inquiry> getAllInquirys(Specification<Inquiry> spec, Pageable pageable) {
		return inquiryDao.findAll(spec, pageable);
	}

	public ResponseEntity<InquiryPageDTO> getInquirys(InquirySearchDTO inquirySearchDTO) {
	
			Integer inquiryId = inquirySearchDTO.getInquiryId(); 
 			String message = inquirySearchDTO.getMessage(); 
 			String sortBy = inquirySearchDTO.getSortBy();
			String sortOrder = inquirySearchDTO.getSortOrder();
			String searchQuery = inquirySearchDTO.getSearchQuery();
			Integer page = inquirySearchDTO.getPage();
			Integer size = inquirySearchDTO.getSize();

	        Specification<Inquiry> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, inquiryId, "inquiryId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, message, "message"); 
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

             cb.like(cb.lower(root.get("message")), "%" + searchQuery.toLowerCase() + "%") 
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

		Page<Inquiry> inquirys = this.getAllInquirys(spec, pageable);
		
		//System.out.println(String.valueOf(inquirys.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(inquirys.getTotalPages()));
		
		List<Inquiry> inquirysList = inquirys.getContent();
		
		InquiryConvertCriteriaDTO convertCriteria = new InquiryConvertCriteriaDTO();
		List<InquiryDTO> inquiryDTOs = this.convertInquirysToInquiryDTOs(inquirysList,convertCriteria);
		
		InquiryPageDTO inquiryPageDTO = new InquiryPageDTO();
		inquiryPageDTO.setInquirys(inquiryDTOs);
		inquiryPageDTO.setTotalElements(inquirys.getTotalElements());
		return ResponseEntity.ok(inquiryPageDTO);
	}

	public List<InquiryDTO> convertInquirysToInquiryDTOs(List<Inquiry> inquirys, InquiryConvertCriteriaDTO convertCriteria) {
		
		List<InquiryDTO> inquiryDTOs = new ArrayList<InquiryDTO>();
		
		for (Inquiry inquiry : inquirys) {
			inquiryDTOs.add(convertInquiryToInquiryDTO(inquiry,convertCriteria));
		}
		
		return inquiryDTOs;

	}
	
	public InquiryDTO convertInquiryToInquiryDTO(Inquiry inquiry, InquiryConvertCriteriaDTO convertCriteria) {
		
		InquiryDTO inquiryDTO = new InquiryDTO();
		
		inquiryDTO.setInquiryId(inquiry.getInquiryId());

	
		inquiryDTO.setMessage(inquiry.getMessage());

	

		
		return inquiryDTO;
	}

	public ResultDTO updateInquiry(InquiryDTO inquiryDTO, RequestDTO requestDTO) {
		
		Inquiry inquiry = inquiryDao.getById(inquiryDTO.getInquiryId());

		inquiry.setInquiryId(ControllerUtils.setValue(inquiry.getInquiryId(), inquiryDTO.getInquiryId()));

		inquiry.setMessage(ControllerUtils.setValue(inquiry.getMessage(), inquiryDTO.getMessage()));



        inquiry = inquiryDao.save(inquiry);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public InquiryDTO getInquiryDTOById(Integer inquiryId) {
	
		Inquiry inquiry = inquiryDao.getById(inquiryId);
			
		
		InquiryConvertCriteriaDTO convertCriteria = new InquiryConvertCriteriaDTO();
		return(this.convertInquiryToInquiryDTO(inquiry,convertCriteria));
	}







}
