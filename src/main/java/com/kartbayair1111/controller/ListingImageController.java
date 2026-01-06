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

import com.kartbayair1111.domain.ListingImage;
import com.kartbayair1111.dto.ListingImageDTO;
import com.kartbayair1111.dto.ListingImageSearchDTO;
import com.kartbayair1111.dto.ListingImagePageDTO;
import com.kartbayair1111.service.ListingImageService;
import com.kartbayair1111.dto.common.RequestDTO;
import com.kartbayair1111.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/listingImage")
@RestController
public class ListingImageController {

	private final static Logger logger = LoggerFactory.getLogger(ListingImageController.class);

	@Autowired
	ListingImageService listingImageService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<ListingImage> getAll() {

		List<ListingImage> listingImages = listingImageService.findAll();
		
		return listingImages;	
	}

	@GetMapping(value = "/{listingImageId}")
	@ResponseBody
	public ListingImageDTO getListingImage(@PathVariable Integer listingImageId) {
		
		return (listingImageService.getListingImageDTOById(listingImageId));
	}

 	@RequestMapping(value = "/addListingImage", method = RequestMethod.POST)
	public ResponseEntity<?> addListingImage(@RequestBody ListingImageDTO listingImageDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = listingImageService.addListingImage(listingImageDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/listingImages")
	public ResponseEntity<ListingImagePageDTO> getListingImages(ListingImageSearchDTO listingImageSearchDTO) {
 
		return listingImageService.getListingImages(listingImageSearchDTO);
	}	

	@RequestMapping(value = "/updateListingImage", method = RequestMethod.POST)
	public ResponseEntity<?> updateListingImage(@RequestBody ListingImageDTO listingImageDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = listingImageService.updateListingImage(listingImageDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}



}
