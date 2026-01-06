package com.kartbayair1111.dao;

import java.util.List;

import com.kartbayair1111.dao.GenericDAO;
import com.kartbayair1111.domain.HostVerification;





public interface HostVerificationDAO extends GenericDAO<HostVerification, Integer> {
  
	List<HostVerification> findAll();
	






}


