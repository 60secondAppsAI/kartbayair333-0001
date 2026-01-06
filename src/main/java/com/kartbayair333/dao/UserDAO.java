package com.kartbayair333.dao;

import java.util.List;

import com.kartbayair333.dao.GenericDAO;
import com.kartbayair333.domain.User;

import java.util.Optional;




public interface UserDAO extends GenericDAO<User, Integer> {
  
	List<User> findAll();
	






}


