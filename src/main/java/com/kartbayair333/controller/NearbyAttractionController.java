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

import com.kartbayair333.domain.NearbyAttraction;
import com.kartbayair333.dto.NearbyAttractionDTO;
import com.kartbayair333.dto.NearbyAttractionSearchDTO;
import com.kartbayair333.dto.NearbyAttractionPageDTO;
import com.kartbayair333.service.NearbyAttractionService;
import com.kartbayair333.dto.common.RequestDTO;
import com.kartbayair333.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/nearbyAttraction")
@RestController
public class NearbyAttractionController {

	private final static Logger logger = LoggerFactory.getLogger(NearbyAttractionController.class);

	@Autowired
	NearbyAttractionService nearbyAttractionService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<NearbyAttraction> getAll() {

		List<NearbyAttraction> nearbyAttractions = nearbyAttractionService.findAll();
		
		return nearbyAttractions;	
	}

	@GetMapping(value = "/{nearbyAttractionId}")
	@ResponseBody
	public NearbyAttractionDTO getNearbyAttraction(@PathVariable Integer nearbyAttractionId) {
		
		return (nearbyAttractionService.getNearbyAttractionDTOById(nearbyAttractionId));
	}

 	@RequestMapping(value = "/addNearbyAttraction", method = RequestMethod.POST)
	public ResponseEntity<?> addNearbyAttraction(@RequestBody NearbyAttractionDTO nearbyAttractionDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = nearbyAttractionService.addNearbyAttraction(nearbyAttractionDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/nearbyAttractions")
	public ResponseEntity<NearbyAttractionPageDTO> getNearbyAttractions(NearbyAttractionSearchDTO nearbyAttractionSearchDTO) {
 
		return nearbyAttractionService.getNearbyAttractions(nearbyAttractionSearchDTO);
	}	

	@RequestMapping(value = "/updateNearbyAttraction", method = RequestMethod.POST)
	public ResponseEntity<?> updateNearbyAttraction(@RequestBody NearbyAttractionDTO nearbyAttractionDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = nearbyAttractionService.updateNearbyAttraction(nearbyAttractionDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}



}
