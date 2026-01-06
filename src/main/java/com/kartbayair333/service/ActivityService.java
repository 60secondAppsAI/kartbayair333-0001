package com.kartbayair333.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.kartbayair333.domain.Activity;
import com.kartbayair333.dto.ActivityDTO;
import com.kartbayair333.dto.ActivitySearchDTO;
import com.kartbayair333.dto.ActivityPageDTO;
import com.kartbayair333.dto.ActivityConvertCriteriaDTO;
import com.kartbayair333.service.GenericService;
import com.kartbayair333.dto.common.RequestDTO;
import com.kartbayair333.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface ActivityService extends GenericService<Activity, Integer> {

	List<Activity> findAll();

	ResultDTO addActivity(ActivityDTO activityDTO, RequestDTO requestDTO);

	ResultDTO updateActivity(ActivityDTO activityDTO, RequestDTO requestDTO);

    Page<Activity> getAllActivitys(Pageable pageable);

    Page<Activity> getAllActivitys(Specification<Activity> spec, Pageable pageable);

	ResponseEntity<ActivityPageDTO> getActivitys(ActivitySearchDTO activitySearchDTO);
	
	List<ActivityDTO> convertActivitysToActivityDTOs(List<Activity> activitys, ActivityConvertCriteriaDTO convertCriteria);

	ActivityDTO getActivityDTOById(Integer activityId);







}





