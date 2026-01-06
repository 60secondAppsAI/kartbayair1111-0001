package com.kartbayair1111.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.kartbayair1111.domain.Avatar;
import com.kartbayair1111.dto.AvatarDTO;
import com.kartbayair1111.dto.AvatarSearchDTO;
import com.kartbayair1111.dto.AvatarPageDTO;
import com.kartbayair1111.dto.AvatarConvertCriteriaDTO;
import com.kartbayair1111.service.GenericService;
import com.kartbayair1111.dto.common.RequestDTO;
import com.kartbayair1111.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface AvatarService extends GenericService<Avatar, Integer> {

	List<Avatar> findAll();

	ResultDTO addAvatar(AvatarDTO avatarDTO, RequestDTO requestDTO);

	ResultDTO updateAvatar(AvatarDTO avatarDTO, RequestDTO requestDTO);

    Page<Avatar> getAllAvatars(Pageable pageable);

    Page<Avatar> getAllAvatars(Specification<Avatar> spec, Pageable pageable);

	ResponseEntity<AvatarPageDTO> getAvatars(AvatarSearchDTO avatarSearchDTO);
	
	List<AvatarDTO> convertAvatarsToAvatarDTOs(List<Avatar> avatars, AvatarConvertCriteriaDTO convertCriteria);

	AvatarDTO getAvatarDTOById(Integer avatarId);







}





