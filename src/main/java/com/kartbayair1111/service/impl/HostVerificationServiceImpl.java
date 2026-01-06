package com.kartbayair1111.service.impl;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;



import com.kartbayair1111.dao.GenericDAO;
import com.kartbayair1111.service.GenericService;
import com.kartbayair1111.service.impl.GenericServiceImpl;
import com.kartbayair1111.dao.HostVerificationDAO;
import com.kartbayair1111.domain.HostVerification;
import com.kartbayair1111.dto.HostVerificationDTO;
import com.kartbayair1111.dto.HostVerificationSearchDTO;
import com.kartbayair1111.dto.HostVerificationPageDTO;
import com.kartbayair1111.dto.HostVerificationConvertCriteriaDTO;
import com.kartbayair1111.dto.common.RequestDTO;
import com.kartbayair1111.dto.common.ResultDTO;
import com.kartbayair1111.service.HostVerificationService;
import com.kartbayair1111.util.ControllerUtils;





@Service
public class HostVerificationServiceImpl extends GenericServiceImpl<HostVerification, Integer> implements HostVerificationService {

    private final static Logger logger = LoggerFactory.getLogger(HostVerificationServiceImpl.class);

	@Autowired
	HostVerificationDAO hostVerificationDao;

	


	@Override
	public GenericDAO<HostVerification, Integer> getDAO() {
		return (GenericDAO<HostVerification, Integer>) hostVerificationDao;
	}
	
	public List<HostVerification> findAll () {
		List<HostVerification> hostVerifications = hostVerificationDao.findAll();
		
		return hostVerifications;	
		
	}

	public ResultDTO addHostVerification(HostVerificationDTO hostVerificationDTO, RequestDTO requestDTO) {

		HostVerification hostVerification = new HostVerification();

		hostVerification.setHostVerificationId(hostVerificationDTO.getHostVerificationId());


		hostVerification.setVerified(hostVerificationDTO.getVerified());


		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());

		hostVerification = hostVerificationDao.save(hostVerification);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<HostVerification> getAllHostVerifications(Pageable pageable) {
		return hostVerificationDao.findAll(pageable);
	}

	public Page<HostVerification> getAllHostVerifications(Specification<HostVerification> spec, Pageable pageable) {
		return hostVerificationDao.findAll(spec, pageable);
	}

	public ResponseEntity<HostVerificationPageDTO> getHostVerifications(HostVerificationSearchDTO hostVerificationSearchDTO) {
	
			Integer hostVerificationId = hostVerificationSearchDTO.getHostVerificationId(); 
  			String sortBy = hostVerificationSearchDTO.getSortBy();
			String sortOrder = hostVerificationSearchDTO.getSortOrder();
			String searchQuery = hostVerificationSearchDTO.getSearchQuery();
			Integer page = hostVerificationSearchDTO.getPage();
			Integer size = hostVerificationSearchDTO.getSize();

	        Specification<HostVerification> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, hostVerificationId, "hostVerificationId"); 
			
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

		));}
		
		Sort sort = Sort.unsorted();
		if (sortBy != null && !sortBy.isEmpty() && sortOrder != null && !sortOrder.isEmpty()) {
			if (sortOrder.equalsIgnoreCase("asc")) {
				sort = Sort.by(sortBy).ascending();
			} else if (sortOrder.equalsIgnoreCase("desc")) {
				sort = Sort.by(sortBy).descending();
			}
		}
		Pageable pageable = PageRequest.of(page, size, sort);

		Page<HostVerification> hostVerifications = this.getAllHostVerifications(spec, pageable);
		
		//System.out.println(String.valueOf(hostVerifications.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(hostVerifications.getTotalPages()));
		
		List<HostVerification> hostVerificationsList = hostVerifications.getContent();
		
		HostVerificationConvertCriteriaDTO convertCriteria = new HostVerificationConvertCriteriaDTO();
		List<HostVerificationDTO> hostVerificationDTOs = this.convertHostVerificationsToHostVerificationDTOs(hostVerificationsList,convertCriteria);
		
		HostVerificationPageDTO hostVerificationPageDTO = new HostVerificationPageDTO();
		hostVerificationPageDTO.setHostVerifications(hostVerificationDTOs);
		hostVerificationPageDTO.setTotalElements(hostVerifications.getTotalElements());
		return ResponseEntity.ok(hostVerificationPageDTO);
	}

	public List<HostVerificationDTO> convertHostVerificationsToHostVerificationDTOs(List<HostVerification> hostVerifications, HostVerificationConvertCriteriaDTO convertCriteria) {
		
		List<HostVerificationDTO> hostVerificationDTOs = new ArrayList<HostVerificationDTO>();
		
		for (HostVerification hostVerification : hostVerifications) {
			hostVerificationDTOs.add(convertHostVerificationToHostVerificationDTO(hostVerification,convertCriteria));
		}
		
		return hostVerificationDTOs;

	}
	
	public HostVerificationDTO convertHostVerificationToHostVerificationDTO(HostVerification hostVerification, HostVerificationConvertCriteriaDTO convertCriteria) {
		
		HostVerificationDTO hostVerificationDTO = new HostVerificationDTO();
		
		hostVerificationDTO.setHostVerificationId(hostVerification.getHostVerificationId());

	
		hostVerificationDTO.setVerified(hostVerification.getVerified());

	

		
		return hostVerificationDTO;
	}

	public ResultDTO updateHostVerification(HostVerificationDTO hostVerificationDTO, RequestDTO requestDTO) {
		
		HostVerification hostVerification = hostVerificationDao.getById(hostVerificationDTO.getHostVerificationId());

		hostVerification.setHostVerificationId(ControllerUtils.setValue(hostVerification.getHostVerificationId(), hostVerificationDTO.getHostVerificationId()));

		hostVerification.setVerified(ControllerUtils.setValue(hostVerification.getVerified(), hostVerificationDTO.getVerified()));



        hostVerification = hostVerificationDao.save(hostVerification);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public HostVerificationDTO getHostVerificationDTOById(Integer hostVerificationId) {
	
		HostVerification hostVerification = hostVerificationDao.getById(hostVerificationId);
			
		
		HostVerificationConvertCriteriaDTO convertCriteria = new HostVerificationConvertCriteriaDTO();
		return(this.convertHostVerificationToHostVerificationDTO(hostVerification,convertCriteria));
	}







}
