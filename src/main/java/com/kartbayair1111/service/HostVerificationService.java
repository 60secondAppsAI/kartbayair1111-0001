package com.kartbayair1111.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.kartbayair1111.domain.HostVerification;
import com.kartbayair1111.dto.HostVerificationDTO;
import com.kartbayair1111.dto.HostVerificationSearchDTO;
import com.kartbayair1111.dto.HostVerificationPageDTO;
import com.kartbayair1111.dto.HostVerificationConvertCriteriaDTO;
import com.kartbayair1111.service.GenericService;
import com.kartbayair1111.dto.common.RequestDTO;
import com.kartbayair1111.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface HostVerificationService extends GenericService<HostVerification, Integer> {

	List<HostVerification> findAll();

	ResultDTO addHostVerification(HostVerificationDTO hostVerificationDTO, RequestDTO requestDTO);

	ResultDTO updateHostVerification(HostVerificationDTO hostVerificationDTO, RequestDTO requestDTO);

    Page<HostVerification> getAllHostVerifications(Pageable pageable);

    Page<HostVerification> getAllHostVerifications(Specification<HostVerification> spec, Pageable pageable);

	ResponseEntity<HostVerificationPageDTO> getHostVerifications(HostVerificationSearchDTO hostVerificationSearchDTO);
	
	List<HostVerificationDTO> convertHostVerificationsToHostVerificationDTOs(List<HostVerification> hostVerifications, HostVerificationConvertCriteriaDTO convertCriteria);

	HostVerificationDTO getHostVerificationDTOById(Integer hostVerificationId);







}





