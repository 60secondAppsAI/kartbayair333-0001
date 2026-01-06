package com.kartbayair333.dao;

import java.util.List;

import com.kartbayair333.dao.GenericDAO;
import com.kartbayair333.domain.Activity;





public interface ActivityDAO extends GenericDAO<Activity, Integer> {
  
	List<Activity> findAll();
	






}


