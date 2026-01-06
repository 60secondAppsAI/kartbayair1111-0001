package com.kartbayair1111.dao;

import java.util.List;

import com.kartbayair1111.dao.GenericDAO;
import com.kartbayair1111.domain.Avatar;





public interface AvatarDAO extends GenericDAO<Avatar, Integer> {
  
	List<Avatar> findAll();
	






}


