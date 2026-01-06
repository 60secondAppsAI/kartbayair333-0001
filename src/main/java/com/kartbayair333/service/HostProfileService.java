package com.kartbayair333.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.kartbayair333.domain.HostProfile;
import com.kartbayair333.dto.HostProfileDTO;
import com.kartbayair333.dto.HostProfileSearchDTO;
import com.kartbayair333.dto.HostProfilePageDTO;
import com.kartbayair333.dto.HostProfileConvertCriteriaDTO;
import com.kartbayair333.service.GenericService;
import com.kartbayair333.dto.common.RequestDTO;
import com.kartbayair333.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface HostProfileService extends GenericService<HostProfile, Integer> {

	List<HostProfile> findAll();

	ResultDTO addHostProfile(HostProfileDTO hostProfileDTO, RequestDTO requestDTO);

	ResultDTO updateHostProfile(HostProfileDTO hostProfileDTO, RequestDTO requestDTO);

    Page<HostProfile> getAllHostProfiles(Pageable pageable);

    Page<HostProfile> getAllHostProfiles(Specification<HostProfile> spec, Pageable pageable);

	ResponseEntity<HostProfilePageDTO> getHostProfiles(HostProfileSearchDTO hostProfileSearchDTO);
	
	List<HostProfileDTO> convertHostProfilesToHostProfileDTOs(List<HostProfile> hostProfiles, HostProfileConvertCriteriaDTO convertCriteria);

	HostProfileDTO getHostProfileDTOById(Integer hostProfileId);







}





