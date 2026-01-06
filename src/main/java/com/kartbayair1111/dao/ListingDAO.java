package com.kartbayair1111.dao;

import java.util.List;

import com.kartbayair1111.dao.GenericDAO;
import com.kartbayair1111.domain.Listing;





public interface ListingDAO extends GenericDAO<Listing, Integer> {
  
	List<Listing> findAll();
	






}


