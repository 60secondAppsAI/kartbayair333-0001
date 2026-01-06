package com.kartbayair333.dao;

import java.util.List;

import com.kartbayair333.dao.GenericDAO;
import com.kartbayair333.domain.PropertyImage;





public interface PropertyImageDAO extends GenericDAO<PropertyImage, Integer> {
  
	List<PropertyImage> findAll();
	






}


