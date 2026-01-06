package com.kartbayair333.dao;

import java.util.List;

import com.kartbayair333.dao.GenericDAO;
import com.kartbayair333.domain.Message;





public interface MessageDAO extends GenericDAO<Message, Integer> {
  
	List<Message> findAll();
	






}


