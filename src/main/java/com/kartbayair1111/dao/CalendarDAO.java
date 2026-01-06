package com.kartbayair1111.dao;

import java.util.List;

import com.kartbayair1111.dao.GenericDAO;
import com.kartbayair1111.domain.Calendar;





public interface CalendarDAO extends GenericDAO<Calendar, Integer> {
  
	List<Calendar> findAll();
	






}


