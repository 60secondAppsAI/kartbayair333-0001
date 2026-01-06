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
import com.kartbayair333.dao.HostProfileDAO;
import com.kartbayair333.domain.HostProfile;
import com.kartbayair333.dto.HostProfileDTO;
import com.kartbayair333.dto.HostProfileSearchDTO;
import com.kartbayair333.dto.HostProfilePageDTO;
import com.kartbayair333.dto.HostProfileConvertCriteriaDTO;
import com.kartbayair333.dto.common.RequestDTO;
import com.kartbayair333.dto.common.ResultDTO;
import com.kartbayair333.service.HostProfileService;
import com.kartbayair333.util.ControllerUtils;





@Service
public class HostProfileServiceImpl extends GenericServiceImpl<HostProfile, Integer> implements HostProfileService {

    private final static Logger logger = LoggerFactory.getLogger(HostProfileServiceImpl.class);

	@Autowired
	HostProfileDAO hostProfileDao;

	


	@Override
	public GenericDAO<HostProfile, Integer> getDAO() {
		return (GenericDAO<HostProfile, Integer>) hostProfileDao;
	}
	
	public List<HostProfile> findAll () {
		List<HostProfile> hostProfiles = hostProfileDao.findAll();
		
		return hostProfiles;	
		
	}

	public ResultDTO addHostProfile(HostProfileDTO hostProfileDTO, RequestDTO requestDTO) {

		HostProfile hostProfile = new HostProfile();

		hostProfile.setHostProfileId(hostProfileDTO.getHostProfileId());


		hostProfile.setBiography(hostProfileDTO.getBiography());


		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());

		hostProfile = hostProfileDao.save(hostProfile);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<HostProfile> getAllHostProfiles(Pageable pageable) {
		return hostProfileDao.findAll(pageable);
	}

	public Page<HostProfile> getAllHostProfiles(Specification<HostProfile> spec, Pageable pageable) {
		return hostProfileDao.findAll(spec, pageable);
	}

	public ResponseEntity<HostProfilePageDTO> getHostProfiles(HostProfileSearchDTO hostProfileSearchDTO) {
	
			Integer hostProfileId = hostProfileSearchDTO.getHostProfileId(); 
 			String biography = hostProfileSearchDTO.getBiography(); 
 			String sortBy = hostProfileSearchDTO.getSortBy();
			String sortOrder = hostProfileSearchDTO.getSortOrder();
			String searchQuery = hostProfileSearchDTO.getSearchQuery();
			Integer page = hostProfileSearchDTO.getPage();
			Integer size = hostProfileSearchDTO.getSize();

	        Specification<HostProfile> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, hostProfileId, "hostProfileId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, biography, "biography"); 
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

             cb.like(cb.lower(root.get("biography")), "%" + searchQuery.toLowerCase() + "%") 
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

		Page<HostProfile> hostProfiles = this.getAllHostProfiles(spec, pageable);
		
		//System.out.println(String.valueOf(hostProfiles.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(hostProfiles.getTotalPages()));
		
		List<HostProfile> hostProfilesList = hostProfiles.getContent();
		
		HostProfileConvertCriteriaDTO convertCriteria = new HostProfileConvertCriteriaDTO();
		List<HostProfileDTO> hostProfileDTOs = this.convertHostProfilesToHostProfileDTOs(hostProfilesList,convertCriteria);
		
		HostProfilePageDTO hostProfilePageDTO = new HostProfilePageDTO();
		hostProfilePageDTO.setHostProfiles(hostProfileDTOs);
		hostProfilePageDTO.setTotalElements(hostProfiles.getTotalElements());
		return ResponseEntity.ok(hostProfilePageDTO);
	}

	public List<HostProfileDTO> convertHostProfilesToHostProfileDTOs(List<HostProfile> hostProfiles, HostProfileConvertCriteriaDTO convertCriteria) {
		
		List<HostProfileDTO> hostProfileDTOs = new ArrayList<HostProfileDTO>();
		
		for (HostProfile hostProfile : hostProfiles) {
			hostProfileDTOs.add(convertHostProfileToHostProfileDTO(hostProfile,convertCriteria));
		}
		
		return hostProfileDTOs;

	}
	
	public HostProfileDTO convertHostProfileToHostProfileDTO(HostProfile hostProfile, HostProfileConvertCriteriaDTO convertCriteria) {
		
		HostProfileDTO hostProfileDTO = new HostProfileDTO();
		
		hostProfileDTO.setHostProfileId(hostProfile.getHostProfileId());

	
		hostProfileDTO.setBiography(hostProfile.getBiography());

	

		
		return hostProfileDTO;
	}

	public ResultDTO updateHostProfile(HostProfileDTO hostProfileDTO, RequestDTO requestDTO) {
		
		HostProfile hostProfile = hostProfileDao.getById(hostProfileDTO.getHostProfileId());

		hostProfile.setHostProfileId(ControllerUtils.setValue(hostProfile.getHostProfileId(), hostProfileDTO.getHostProfileId()));

		hostProfile.setBiography(ControllerUtils.setValue(hostProfile.getBiography(), hostProfileDTO.getBiography()));



        hostProfile = hostProfileDao.save(hostProfile);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public HostProfileDTO getHostProfileDTOById(Integer hostProfileId) {
	
		HostProfile hostProfile = hostProfileDao.getById(hostProfileId);
			
		
		HostProfileConvertCriteriaDTO convertCriteria = new HostProfileConvertCriteriaDTO();
		return(this.convertHostProfileToHostProfileDTO(hostProfile,convertCriteria));
	}







}
