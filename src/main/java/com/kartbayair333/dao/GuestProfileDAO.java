package com.kartbayair333.dao;

import java.util.List;

import com.kartbayair333.dao.GenericDAO;
import com.kartbayair333.domain.GuestProfile;





public interface GuestProfileDAO extends GenericDAO<GuestProfile, Integer> {
  
	List<GuestProfile> findAll();
	






}


