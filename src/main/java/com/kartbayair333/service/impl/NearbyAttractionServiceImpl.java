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
import com.kartbayair333.dao.NearbyAttractionDAO;
import com.kartbayair333.domain.NearbyAttraction;
import com.kartbayair333.dto.NearbyAttractionDTO;
import com.kartbayair333.dto.NearbyAttractionSearchDTO;
import com.kartbayair333.dto.NearbyAttractionPageDTO;
import com.kartbayair333.dto.NearbyAttractionConvertCriteriaDTO;
import com.kartbayair333.dto.common.RequestDTO;
import com.kartbayair333.dto.common.ResultDTO;
import com.kartbayair333.service.NearbyAttractionService;
import com.kartbayair333.util.ControllerUtils;





@Service
public class NearbyAttractionServiceImpl extends GenericServiceImpl<NearbyAttraction, Integer> implements NearbyAttractionService {

    private final static Logger logger = LoggerFactory.getLogger(NearbyAttractionServiceImpl.class);

	@Autowired
	NearbyAttractionDAO nearbyAttractionDao;

	


	@Override
	public GenericDAO<NearbyAttraction, Integer> getDAO() {
		return (GenericDAO<NearbyAttraction, Integer>) nearbyAttractionDao;
	}
	
	public List<NearbyAttraction> findAll () {
		List<NearbyAttraction> nearbyAttractions = nearbyAttractionDao.findAll();
		
		return nearbyAttractions;	
		
	}

	public ResultDTO addNearbyAttraction(NearbyAttractionDTO nearbyAttractionDTO, RequestDTO requestDTO) {

		NearbyAttraction nearbyAttraction = new NearbyAttraction();

		nearbyAttraction.setNearbyAttractionId(nearbyAttractionDTO.getNearbyAttractionId());


		nearbyAttraction.setName(nearbyAttractionDTO.getName());


		nearbyAttraction.setDescription(nearbyAttractionDTO.getDescription());


		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());

		nearbyAttraction = nearbyAttractionDao.save(nearbyAttraction);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<NearbyAttraction> getAllNearbyAttractions(Pageable pageable) {
		return nearbyAttractionDao.findAll(pageable);
	}

	public Page<NearbyAttraction> getAllNearbyAttractions(Specification<NearbyAttraction> spec, Pageable pageable) {
		return nearbyAttractionDao.findAll(spec, pageable);
	}

	public ResponseEntity<NearbyAttractionPageDTO> getNearbyAttractions(NearbyAttractionSearchDTO nearbyAttractionSearchDTO) {
	
			Integer nearbyAttractionId = nearbyAttractionSearchDTO.getNearbyAttractionId(); 
 			String name = nearbyAttractionSearchDTO.getName(); 
 			String description = nearbyAttractionSearchDTO.getDescription(); 
 			String sortBy = nearbyAttractionSearchDTO.getSortBy();
			String sortOrder = nearbyAttractionSearchDTO.getSortOrder();
			String searchQuery = nearbyAttractionSearchDTO.getSearchQuery();
			Integer page = nearbyAttractionSearchDTO.getPage();
			Integer size = nearbyAttractionSearchDTO.getSize();

	        Specification<NearbyAttraction> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, nearbyAttractionId, "nearbyAttractionId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, name, "name"); 
			
			spec = ControllerUtils.andIfNecessary(spec, description, "description"); 
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

             cb.like(cb.lower(root.get("name")), "%" + searchQuery.toLowerCase() + "%") 
             , cb.like(cb.lower(root.get("description")), "%" + searchQuery.toLowerCase() + "%") 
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

		Page<NearbyAttraction> nearbyAttractions = this.getAllNearbyAttractions(spec, pageable);
		
		//System.out.println(String.valueOf(nearbyAttractions.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(nearbyAttractions.getTotalPages()));
		
		List<NearbyAttraction> nearbyAttractionsList = nearbyAttractions.getContent();
		
		NearbyAttractionConvertCriteriaDTO convertCriteria = new NearbyAttractionConvertCriteriaDTO();
		List<NearbyAttractionDTO> nearbyAttractionDTOs = this.convertNearbyAttractionsToNearbyAttractionDTOs(nearbyAttractionsList,convertCriteria);
		
		NearbyAttractionPageDTO nearbyAttractionPageDTO = new NearbyAttractionPageDTO();
		nearbyAttractionPageDTO.setNearbyAttractions(nearbyAttractionDTOs);
		nearbyAttractionPageDTO.setTotalElements(nearbyAttractions.getTotalElements());
		return ResponseEntity.ok(nearbyAttractionPageDTO);
	}

	public List<NearbyAttractionDTO> convertNearbyAttractionsToNearbyAttractionDTOs(List<NearbyAttraction> nearbyAttractions, NearbyAttractionConvertCriteriaDTO convertCriteria) {
		
		List<NearbyAttractionDTO> nearbyAttractionDTOs = new ArrayList<NearbyAttractionDTO>();
		
		for (NearbyAttraction nearbyAttraction : nearbyAttractions) {
			nearbyAttractionDTOs.add(convertNearbyAttractionToNearbyAttractionDTO(nearbyAttraction,convertCriteria));
		}
		
		return nearbyAttractionDTOs;

	}
	
	public NearbyAttractionDTO convertNearbyAttractionToNearbyAttractionDTO(NearbyAttraction nearbyAttraction, NearbyAttractionConvertCriteriaDTO convertCriteria) {
		
		NearbyAttractionDTO nearbyAttractionDTO = new NearbyAttractionDTO();
		
		nearbyAttractionDTO.setNearbyAttractionId(nearbyAttraction.getNearbyAttractionId());

	
		nearbyAttractionDTO.setName(nearbyAttraction.getName());

	
		nearbyAttractionDTO.setDescription(nearbyAttraction.getDescription());

	

		
		return nearbyAttractionDTO;
	}

	public ResultDTO updateNearbyAttraction(NearbyAttractionDTO nearbyAttractionDTO, RequestDTO requestDTO) {
		
		NearbyAttraction nearbyAttraction = nearbyAttractionDao.getById(nearbyAttractionDTO.getNearbyAttractionId());

		nearbyAttraction.setNearbyAttractionId(ControllerUtils.setValue(nearbyAttraction.getNearbyAttractionId(), nearbyAttractionDTO.getNearbyAttractionId()));

		nearbyAttraction.setName(ControllerUtils.setValue(nearbyAttraction.getName(), nearbyAttractionDTO.getName()));

		nearbyAttraction.setDescription(ControllerUtils.setValue(nearbyAttraction.getDescription(), nearbyAttractionDTO.getDescription()));



        nearbyAttraction = nearbyAttractionDao.save(nearbyAttraction);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public NearbyAttractionDTO getNearbyAttractionDTOById(Integer nearbyAttractionId) {
	
		NearbyAttraction nearbyAttraction = nearbyAttractionDao.getById(nearbyAttractionId);
			
		
		NearbyAttractionConvertCriteriaDTO convertCriteria = new NearbyAttractionConvertCriteriaDTO();
		return(this.convertNearbyAttractionToNearbyAttractionDTO(nearbyAttraction,convertCriteria));
	}







}
