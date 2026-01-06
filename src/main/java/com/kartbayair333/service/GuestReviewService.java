package com.kartbayair333.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.kartbayair333.domain.GuestReview;
import com.kartbayair333.dto.GuestReviewDTO;
import com.kartbayair333.dto.GuestReviewSearchDTO;
import com.kartbayair333.dto.GuestReviewPageDTO;
import com.kartbayair333.dto.GuestReviewConvertCriteriaDTO;
import com.kartbayair333.service.GenericService;
import com.kartbayair333.dto.common.RequestDTO;
import com.kartbayair333.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface GuestReviewService extends GenericService<GuestReview, Integer> {

	List<GuestReview> findAll();

	ResultDTO addGuestReview(GuestReviewDTO guestReviewDTO, RequestDTO requestDTO);

	ResultDTO updateGuestReview(GuestReviewDTO guestReviewDTO, RequestDTO requestDTO);

    Page<GuestReview> getAllGuestReviews(Pageable pageable);

    Page<GuestReview> getAllGuestReviews(Specification<GuestReview> spec, Pageable pageable);

	ResponseEntity<GuestReviewPageDTO> getGuestReviews(GuestReviewSearchDTO guestReviewSearchDTO);
	
	List<GuestReviewDTO> convertGuestReviewsToGuestReviewDTOs(List<GuestReview> guestReviews, GuestReviewConvertCriteriaDTO convertCriteria);

	GuestReviewDTO getGuestReviewDTOById(Integer guestReviewId);







}





