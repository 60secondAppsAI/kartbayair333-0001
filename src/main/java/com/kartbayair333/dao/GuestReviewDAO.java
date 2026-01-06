package com.kartbayair333.dao;

import java.util.List;

import com.kartbayair333.dao.GenericDAO;
import com.kartbayair333.domain.GuestReview;





public interface GuestReviewDAO extends GenericDAO<GuestReview, Integer> {
  
	List<GuestReview> findAll();
	






}


