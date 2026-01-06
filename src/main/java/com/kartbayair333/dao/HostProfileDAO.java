package com.kartbayair333.dao;

import java.util.List;

import com.kartbayair333.dao.GenericDAO;
import com.kartbayair333.domain.HostProfile;





public interface HostProfileDAO extends GenericDAO<HostProfile, Integer> {
  
	List<HostProfile> findAll();
	






}


