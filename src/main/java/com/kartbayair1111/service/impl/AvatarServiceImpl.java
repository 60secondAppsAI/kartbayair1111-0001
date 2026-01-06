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
import com.kartbayair1111.dao.AvatarDAO;
import com.kartbayair1111.domain.Avatar;
import com.kartbayair1111.dto.AvatarDTO;
import com.kartbayair1111.dto.AvatarSearchDTO;
import com.kartbayair1111.dto.AvatarPageDTO;
import com.kartbayair1111.dto.AvatarConvertCriteriaDTO;
import com.kartbayair1111.dto.common.RequestDTO;
import com.kartbayair1111.dto.common.ResultDTO;
import com.kartbayair1111.service.AvatarService;
import com.kartbayair1111.util.ControllerUtils;





@Service
public class AvatarServiceImpl extends GenericServiceImpl<Avatar, Integer> implements AvatarService {

    private final static Logger logger = LoggerFactory.getLogger(AvatarServiceImpl.class);

	@Autowired
	AvatarDAO avatarDao;

	


	@Override
	public GenericDAO<Avatar, Integer> getDAO() {
		return (GenericDAO<Avatar, Integer>) avatarDao;
	}
	
	public List<Avatar> findAll () {
		List<Avatar> avatars = avatarDao.findAll();
		
		return avatars;	
		
	}

	public ResultDTO addAvatar(AvatarDTO avatarDTO, RequestDTO requestDTO) {

		Avatar avatar = new Avatar();

		avatar.setAvatarId(avatarDTO.getAvatarId());


		avatar.setAvatarImage(avatarDTO.getAvatarImage());


		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());

		avatar = avatarDao.save(avatar);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<Avatar> getAllAvatars(Pageable pageable) {
		return avatarDao.findAll(pageable);
	}

	public Page<Avatar> getAllAvatars(Specification<Avatar> spec, Pageable pageable) {
		return avatarDao.findAll(spec, pageable);
	}

	public ResponseEntity<AvatarPageDTO> getAvatars(AvatarSearchDTO avatarSearchDTO) {
	
			Integer avatarId = avatarSearchDTO.getAvatarId(); 
 			String avatarImage = avatarSearchDTO.getAvatarImage(); 
 			String sortBy = avatarSearchDTO.getSortBy();
			String sortOrder = avatarSearchDTO.getSortOrder();
			String searchQuery = avatarSearchDTO.getSearchQuery();
			Integer page = avatarSearchDTO.getPage();
			Integer size = avatarSearchDTO.getSize();

	        Specification<Avatar> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, avatarId, "avatarId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, avatarImage, "avatarImage"); 
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

             cb.like(cb.lower(root.get("avatarImage")), "%" + searchQuery.toLowerCase() + "%") 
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

		Page<Avatar> avatars = this.getAllAvatars(spec, pageable);
		
		//System.out.println(String.valueOf(avatars.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(avatars.getTotalPages()));
		
		List<Avatar> avatarsList = avatars.getContent();
		
		AvatarConvertCriteriaDTO convertCriteria = new AvatarConvertCriteriaDTO();
		List<AvatarDTO> avatarDTOs = this.convertAvatarsToAvatarDTOs(avatarsList,convertCriteria);
		
		AvatarPageDTO avatarPageDTO = new AvatarPageDTO();
		avatarPageDTO.setAvatars(avatarDTOs);
		avatarPageDTO.setTotalElements(avatars.getTotalElements());
		return ResponseEntity.ok(avatarPageDTO);
	}

	public List<AvatarDTO> convertAvatarsToAvatarDTOs(List<Avatar> avatars, AvatarConvertCriteriaDTO convertCriteria) {
		
		List<AvatarDTO> avatarDTOs = new ArrayList<AvatarDTO>();
		
		for (Avatar avatar : avatars) {
			avatarDTOs.add(convertAvatarToAvatarDTO(avatar,convertCriteria));
		}
		
		return avatarDTOs;

	}
	
	public AvatarDTO convertAvatarToAvatarDTO(Avatar avatar, AvatarConvertCriteriaDTO convertCriteria) {
		
		AvatarDTO avatarDTO = new AvatarDTO();
		
		avatarDTO.setAvatarId(avatar.getAvatarId());

	
		avatarDTO.setAvatarImage(avatar.getAvatarImage());

	

		
		return avatarDTO;
	}

	public ResultDTO updateAvatar(AvatarDTO avatarDTO, RequestDTO requestDTO) {
		
		Avatar avatar = avatarDao.getById(avatarDTO.getAvatarId());

		avatar.setAvatarId(ControllerUtils.setValue(avatar.getAvatarId(), avatarDTO.getAvatarId()));

		avatar.setAvatarImage(ControllerUtils.setValue(avatar.getAvatarImage(), avatarDTO.getAvatarImage()));



        avatar = avatarDao.save(avatar);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public AvatarDTO getAvatarDTOById(Integer avatarId) {
	
		Avatar avatar = avatarDao.getById(avatarId);
			
		
		AvatarConvertCriteriaDTO convertCriteria = new AvatarConvertCriteriaDTO();
		return(this.convertAvatarToAvatarDTO(avatar,convertCriteria));
	}







}
