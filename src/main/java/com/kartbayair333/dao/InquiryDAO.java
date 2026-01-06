package com.kartbayair333.dao;

import java.util.List;

import com.kartbayair333.dao.GenericDAO;
import com.kartbayair333.domain.Inquiry;





public interface InquiryDAO extends GenericDAO<Inquiry, Integer> {
  
	List<Inquiry> findAll();
	






}


