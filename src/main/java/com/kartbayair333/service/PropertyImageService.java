package com.kartbayair333.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.kartbayair333.domain.PropertyImage;
import com.kartbayair333.dto.PropertyImageDTO;
import com.kartbayair333.dto.PropertyImageSearchDTO;
import com.kartbayair333.dto.PropertyImagePageDTO;
import com.kartbayair333.dto.PropertyImageConvertCriteriaDTO;
import com.kartbayair333.service.GenericService;
import com.kartbayair333.dto.common.RequestDTO;
import com.kartbayair333.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface PropertyImageService extends GenericService<PropertyImage, Integer> {

	List<PropertyImage> findAll();

	ResultDTO addPropertyImage(PropertyImageDTO propertyImageDTO, RequestDTO requestDTO);

	ResultDTO updatePropertyImage(PropertyImageDTO propertyImageDTO, RequestDTO requestDTO);

    Page<PropertyImage> getAllPropertyImages(Pageable pageable);

    Page<PropertyImage> getAllPropertyImages(Specification<PropertyImage> spec, Pageable pageable);

	ResponseEntity<PropertyImagePageDTO> getPropertyImages(PropertyImageSearchDTO propertyImageSearchDTO);
	
	List<PropertyImageDTO> convertPropertyImagesToPropertyImageDTOs(List<PropertyImage> propertyImages, PropertyImageConvertCriteriaDTO convertCriteria);

	PropertyImageDTO getPropertyImageDTOById(Integer propertyImageId);







}





