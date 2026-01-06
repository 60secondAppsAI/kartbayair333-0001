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
import com.kartbayair333.dao.GuestReviewDAO;
import com.kartbayair333.domain.GuestReview;
import com.kartbayair333.dto.GuestReviewDTO;
import com.kartbayair333.dto.GuestReviewSearchDTO;
import com.kartbayair333.dto.GuestReviewPageDTO;
import com.kartbayair333.dto.GuestReviewConvertCriteriaDTO;
import com.kartbayair333.dto.common.RequestDTO;
import com.kartbayair333.dto.common.ResultDTO;
import com.kartbayair333.service.GuestReviewService;
import com.kartbayair333.util.ControllerUtils;





@Service
public class GuestReviewServiceImpl extends GenericServiceImpl<GuestReview, Integer> implements GuestReviewService {

    private final static Logger logger = LoggerFactory.getLogger(GuestReviewServiceImpl.class);

	@Autowired
	GuestReviewDAO guestReviewDao;

	


	@Override
	public GenericDAO<GuestReview, Integer> getDAO() {
		return (GenericDAO<GuestReview, Integer>) guestReviewDao;
	}
	
	public List<GuestReview> findAll () {
		List<GuestReview> guestReviews = guestReviewDao.findAll();
		
		return guestReviews;	
		
	}

	public ResultDTO addGuestReview(GuestReviewDTO guestReviewDTO, RequestDTO requestDTO) {

		GuestReview guestReview = new GuestReview();

		guestReview.setGuestReviewId(guestReviewDTO.getGuestReviewId());


		guestReview.setRating(guestReviewDTO.getRating());


		guestReview.setComment(guestReviewDTO.getComment());


		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());

		guestReview = guestReviewDao.save(guestReview);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<GuestReview> getAllGuestReviews(Pageable pageable) {
		return guestReviewDao.findAll(pageable);
	}

	public Page<GuestReview> getAllGuestReviews(Specification<GuestReview> spec, Pageable pageable) {
		return guestReviewDao.findAll(spec, pageable);
	}

	public ResponseEntity<GuestReviewPageDTO> getGuestReviews(GuestReviewSearchDTO guestReviewSearchDTO) {
	
			Integer guestReviewId = guestReviewSearchDTO.getGuestReviewId(); 
  			String comment = guestReviewSearchDTO.getComment(); 
 			String sortBy = guestReviewSearchDTO.getSortBy();
			String sortOrder = guestReviewSearchDTO.getSortOrder();
			String searchQuery = guestReviewSearchDTO.getSearchQuery();
			Integer page = guestReviewSearchDTO.getPage();
			Integer size = guestReviewSearchDTO.getSize();

	        Specification<GuestReview> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, guestReviewId, "guestReviewId"); 
			
			
			spec = ControllerUtils.andIfNecessary(spec, comment, "comment"); 
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

             cb.like(cb.lower(root.get("comment")), "%" + searchQuery.toLowerCase() + "%") 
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

		Page<GuestReview> guestReviews = this.getAllGuestReviews(spec, pageable);
		
		//System.out.println(String.valueOf(guestReviews.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(guestReviews.getTotalPages()));
		
		List<GuestReview> guestReviewsList = guestReviews.getContent();
		
		GuestReviewConvertCriteriaDTO convertCriteria = new GuestReviewConvertCriteriaDTO();
		List<GuestReviewDTO> guestReviewDTOs = this.convertGuestReviewsToGuestReviewDTOs(guestReviewsList,convertCriteria);
		
		GuestReviewPageDTO guestReviewPageDTO = new GuestReviewPageDTO();
		guestReviewPageDTO.setGuestReviews(guestReviewDTOs);
		guestReviewPageDTO.setTotalElements(guestReviews.getTotalElements());
		return ResponseEntity.ok(guestReviewPageDTO);
	}

	public List<GuestReviewDTO> convertGuestReviewsToGuestReviewDTOs(List<GuestReview> guestReviews, GuestReviewConvertCriteriaDTO convertCriteria) {
		
		List<GuestReviewDTO> guestReviewDTOs = new ArrayList<GuestReviewDTO>();
		
		for (GuestReview guestReview : guestReviews) {
			guestReviewDTOs.add(convertGuestReviewToGuestReviewDTO(guestReview,convertCriteria));
		}
		
		return guestReviewDTOs;

	}
	
	public GuestReviewDTO convertGuestReviewToGuestReviewDTO(GuestReview guestReview, GuestReviewConvertCriteriaDTO convertCriteria) {
		
		GuestReviewDTO guestReviewDTO = new GuestReviewDTO();
		
		guestReviewDTO.setGuestReviewId(guestReview.getGuestReviewId());

	
		guestReviewDTO.setRating(guestReview.getRating());

	
		guestReviewDTO.setComment(guestReview.getComment());

	

		
		return guestReviewDTO;
	}

	public ResultDTO updateGuestReview(GuestReviewDTO guestReviewDTO, RequestDTO requestDTO) {
		
		GuestReview guestReview = guestReviewDao.getById(guestReviewDTO.getGuestReviewId());

		guestReview.setGuestReviewId(ControllerUtils.setValue(guestReview.getGuestReviewId(), guestReviewDTO.getGuestReviewId()));

		guestReview.setRating(ControllerUtils.setValue(guestReview.getRating(), guestReviewDTO.getRating()));

		guestReview.setComment(ControllerUtils.setValue(guestReview.getComment(), guestReviewDTO.getComment()));



        guestReview = guestReviewDao.save(guestReview);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public GuestReviewDTO getGuestReviewDTOById(Integer guestReviewId) {
	
		GuestReview guestReview = guestReviewDao.getById(guestReviewId);
			
		
		GuestReviewConvertCriteriaDTO convertCriteria = new GuestReviewConvertCriteriaDTO();
		return(this.convertGuestReviewToGuestReviewDTO(guestReview,convertCriteria));
	}







}
