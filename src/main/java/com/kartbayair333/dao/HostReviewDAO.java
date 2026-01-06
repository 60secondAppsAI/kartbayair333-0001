package com.kartbayair333.dao;

import java.util.List;

import com.kartbayair333.dao.GenericDAO;
import com.kartbayair333.domain.HostReview;





public interface HostReviewDAO extends GenericDAO<HostReview, Integer> {
  
	List<HostReview> findAll();
	






}


