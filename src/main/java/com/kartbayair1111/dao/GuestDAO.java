package com.kartbayair1111.dao;

import java.util.List;

import com.kartbayair1111.dao.GenericDAO;
import com.kartbayair1111.domain.Guest;





public interface GuestDAO extends GenericDAO<Guest, Integer> {
  
	List<Guest> findAll();
	






}


