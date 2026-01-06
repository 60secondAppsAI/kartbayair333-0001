package com.kartbayair333.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.kartbayair333.domain.GuestProfile;
import com.kartbayair333.dto.GuestProfileDTO;
import com.kartbayair333.dto.GuestProfileSearchDTO;
import com.kartbayair333.dto.GuestProfilePageDTO;
import com.kartbayair333.dto.GuestProfileConvertCriteriaDTO;
import com.kartbayair333.service.GenericService;
import com.kartbayair333.dto.common.RequestDTO;
import com.kartbayair333.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface GuestProfileService extends GenericService<GuestProfile, Integer> {

	List<GuestProfile> findAll();

	ResultDTO addGuestProfile(GuestProfileDTO guestProfileDTO, RequestDTO requestDTO);

	ResultDTO updateGuestProfile(GuestProfileDTO guestProfileDTO, RequestDTO requestDTO);

    Page<GuestProfile> getAllGuestProfiles(Pageable pageable);

    Page<GuestProfile> getAllGuestProfiles(Specification<GuestProfile> spec, Pageable pageable);

	ResponseEntity<GuestProfilePageDTO> getGuestProfiles(GuestProfileSearchDTO guestProfileSearchDTO);
	
	List<GuestProfileDTO> convertGuestProfilesToGuestProfileDTOs(List<GuestProfile> guestProfiles, GuestProfileConvertCriteriaDTO convertCriteria);

	GuestProfileDTO getGuestProfileDTOById(Integer guestProfileId);







}





