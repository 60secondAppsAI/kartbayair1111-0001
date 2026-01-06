package com.kartbayair1111.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.kartbayair1111.domain.ListingImage;
import com.kartbayair1111.dto.ListingImageDTO;
import com.kartbayair1111.dto.ListingImageSearchDTO;
import com.kartbayair1111.dto.ListingImagePageDTO;
import com.kartbayair1111.dto.ListingImageConvertCriteriaDTO;
import com.kartbayair1111.service.GenericService;
import com.kartbayair1111.dto.common.RequestDTO;
import com.kartbayair1111.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface ListingImageService extends GenericService<ListingImage, Integer> {

	List<ListingImage> findAll();

	ResultDTO addListingImage(ListingImageDTO listingImageDTO, RequestDTO requestDTO);

	ResultDTO updateListingImage(ListingImageDTO listingImageDTO, RequestDTO requestDTO);

    Page<ListingImage> getAllListingImages(Pageable pageable);

    Page<ListingImage> getAllListingImages(Specification<ListingImage> spec, Pageable pageable);

	ResponseEntity<ListingImagePageDTO> getListingImages(ListingImageSearchDTO listingImageSearchDTO);
	
	List<ListingImageDTO> convertListingImagesToListingImageDTOs(List<ListingImage> listingImages, ListingImageConvertCriteriaDTO convertCriteria);

	ListingImageDTO getListingImageDTOById(Integer listingImageId);







}





