package com.kartbayair1111.dao;

import java.util.List;

import com.kartbayair1111.dao.GenericDAO;
import com.kartbayair1111.domain.Review;





public interface ReviewDAO extends GenericDAO<Review, Integer> {
  
	List<Review> findAll();
	






}


