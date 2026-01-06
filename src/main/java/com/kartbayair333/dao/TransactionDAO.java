package com.kartbayair333.dao;

import java.util.List;

import com.kartbayair333.dao.GenericDAO;
import com.kartbayair333.domain.Transaction;





public interface TransactionDAO extends GenericDAO<Transaction, Integer> {
  
	List<Transaction> findAll();
	






}


