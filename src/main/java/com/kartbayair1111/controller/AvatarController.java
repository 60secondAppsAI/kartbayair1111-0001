package com.kartbayair1111.controller;

import java.io.IOException;
import java.text.MessageFormat;
import java.util.List;
import java.util.ArrayList;


import com.kartbayair1111.util.Util;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.sql.Timestamp;
import java.util.Date;

import com.kartbayair1111.domain.Avatar;
import com.kartbayair1111.dto.AvatarDTO;
import com.kartbayair1111.dto.AvatarSearchDTO;
import com.kartbayair1111.dto.AvatarPageDTO;
import com.kartbayair1111.service.AvatarService;
import com.kartbayair1111.dto.common.RequestDTO;
import com.kartbayair1111.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/avatar")
@RestController
public class AvatarController {

	private final static Logger logger = LoggerFactory.getLogger(AvatarController.class);

	@Autowired
	AvatarService avatarService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<Avatar> getAll() {

		List<Avatar> avatars = avatarService.findAll();
		
		return avatars;	
	}

	@GetMapping(value = "/{avatarId}")
	@ResponseBody
	public AvatarDTO getAvatar(@PathVariable Integer avatarId) {
		
		return (avatarService.getAvatarDTOById(avatarId));
	}

 	@RequestMapping(value = "/addAvatar", method = RequestMethod.POST)
	public ResponseEntity<?> addAvatar(@RequestBody AvatarDTO avatarDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = avatarService.addAvatar(avatarDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/avatars")
	public ResponseEntity<AvatarPageDTO> getAvatars(AvatarSearchDTO avatarSearchDTO) {
 
		return avatarService.getAvatars(avatarSearchDTO);
	}	

	@RequestMapping(value = "/updateAvatar", method = RequestMethod.POST)
	public ResponseEntity<?> updateAvatar(@RequestBody AvatarDTO avatarDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = avatarService.updateAvatar(avatarDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}



}
