package com.kartbayair1111.dao;

import java.util.List;

import com.kartbayair1111.dao.GenericDAO;
import com.kartbayair1111.domain.PropertyType;





public interface PropertyTypeDAO extends GenericDAO<PropertyType, Integer> {
  
	List<PropertyType> findAll();
	






}


