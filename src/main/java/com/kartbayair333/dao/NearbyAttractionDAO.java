package com.kartbayair333.dao;

import java.util.List;

import com.kartbayair333.dao.GenericDAO;
import com.kartbayair333.domain.NearbyAttraction;





public interface NearbyAttractionDAO extends GenericDAO<NearbyAttraction, Integer> {
  
	List<NearbyAttraction> findAll();
	






}


