package com.kartbayair333.dao;

import java.util.List;

import com.kartbayair333.dao.GenericDAO;
import com.kartbayair333.domain.Review;





public interface ReviewDAO extends GenericDAO<Review, Integer> {
  
	List<Review> findAll();
	






}


