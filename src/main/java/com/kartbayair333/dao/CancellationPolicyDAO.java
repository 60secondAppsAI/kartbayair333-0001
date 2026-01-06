package com.kartbayair333.dao;

import java.util.List;

import com.kartbayair333.dao.GenericDAO;
import com.kartbayair333.domain.CancellationPolicy;





public interface CancellationPolicyDAO extends GenericDAO<CancellationPolicy, Integer> {
  
	List<CancellationPolicy> findAll();
	






}


