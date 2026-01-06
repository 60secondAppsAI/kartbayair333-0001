package com.kartbayair333.controller;

import java.io.IOException;
import java.text.MessageFormat;
import java.util.List;
import java.util.ArrayList;


import com.kartbayair333.util.Util;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.sql.Timestamp;
import java.util.Date;

import com.kartbayair333.domain.HostProfile;
import com.kartbayair333.dto.HostProfileDTO;
import com.kartbayair333.dto.HostProfileSearchDTO;
import com.kartbayair333.dto.HostProfilePageDTO;
import com.kartbayair333.service.HostProfileService;
import com.kartbayair333.dto.common.RequestDTO;
import com.kartbayair333.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/hostProfile")
@RestController
public class HostProfileController {

	private final static Logger logger = LoggerFactory.getLogger(HostProfileController.class);

	@Autowired
	HostProfileService hostProfileService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<HostProfile> getAll() {

		List<HostProfile> hostProfiles = hostProfileService.findAll();
		
		return hostProfiles;	
	}

	@GetMapping(value = "/{hostProfileId}")
	@ResponseBody
	public HostProfileDTO getHostProfile(@PathVariable Integer hostProfileId) {
		
		return (hostProfileService.getHostProfileDTOById(hostProfileId));
	}

 	@RequestMapping(value = "/addHostProfile", method = RequestMethod.POST)
	public ResponseEntity<?> addHostProfile(@RequestBody HostProfileDTO hostProfileDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = hostProfileService.addHostProfile(hostProfileDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/hostProfiles")
	public ResponseEntity<HostProfilePageDTO> getHostProfiles(HostProfileSearchDTO hostProfileSearchDTO) {
 
		return hostProfileService.getHostProfiles(hostProfileSearchDTO);
	}	

	@RequestMapping(value = "/updateHostProfile", method = RequestMethod.POST)
	public ResponseEntity<?> updateHostProfile(@RequestBody HostProfileDTO hostProfileDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = hostProfileService.updateHostProfile(hostProfileDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}



}
