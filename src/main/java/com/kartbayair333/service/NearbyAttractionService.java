package com.kartbayair333.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.kartbayair333.domain.NearbyAttraction;
import com.kartbayair333.dto.NearbyAttractionDTO;
import com.kartbayair333.dto.NearbyAttractionSearchDTO;
import com.kartbayair333.dto.NearbyAttractionPageDTO;
import com.kartbayair333.dto.NearbyAttractionConvertCriteriaDTO;
import com.kartbayair333.service.GenericService;
import com.kartbayair333.dto.common.RequestDTO;
import com.kartbayair333.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface NearbyAttractionService extends GenericService<NearbyAttraction, Integer> {

	List<NearbyAttraction> findAll();

	ResultDTO addNearbyAttraction(NearbyAttractionDTO nearbyAttractionDTO, RequestDTO requestDTO);

	ResultDTO updateNearbyAttraction(NearbyAttractionDTO nearbyAttractionDTO, RequestDTO requestDTO);

    Page<NearbyAttraction> getAllNearbyAttractions(Pageable pageable);

    Page<NearbyAttraction> getAllNearbyAttractions(Specification<NearbyAttraction> spec, Pageable pageable);

	ResponseEntity<NearbyAttractionPageDTO> getNearbyAttractions(NearbyAttractionSearchDTO nearbyAttractionSearchDTO);
	
	List<NearbyAttractionDTO> convertNearbyAttractionsToNearbyAttractionDTOs(List<NearbyAttraction> nearbyAttractions, NearbyAttractionConvertCriteriaDTO convertCriteria);

	NearbyAttractionDTO getNearbyAttractionDTOById(Integer nearbyAttractionId);







}





