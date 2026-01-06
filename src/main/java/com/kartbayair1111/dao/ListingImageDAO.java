package com.kartbayair1111.dao;

import java.util.List;

import com.kartbayair1111.dao.GenericDAO;
import com.kartbayair1111.domain.ListingImage;





public interface ListingImageDAO extends GenericDAO<ListingImage, Integer> {
  
	List<ListingImage> findAll();
	






}


