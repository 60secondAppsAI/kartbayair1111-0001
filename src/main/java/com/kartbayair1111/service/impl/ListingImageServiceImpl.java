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
import com.kartbayair1111.dao.ListingImageDAO;
import com.kartbayair1111.domain.ListingImage;
import com.kartbayair1111.dto.ListingImageDTO;
import com.kartbayair1111.dto.ListingImageSearchDTO;
import com.kartbayair1111.dto.ListingImagePageDTO;
import com.kartbayair1111.dto.ListingImageConvertCriteriaDTO;
import com.kartbayair1111.dto.common.RequestDTO;
import com.kartbayair1111.dto.common.ResultDTO;
import com.kartbayair1111.service.ListingImageService;
import com.kartbayair1111.util.ControllerUtils;





@Service
public class ListingImageServiceImpl extends GenericServiceImpl<ListingImage, Integer> implements ListingImageService {

    private final static Logger logger = LoggerFactory.getLogger(ListingImageServiceImpl.class);

	@Autowired
	ListingImageDAO listingImageDao;

	


	@Override
	public GenericDAO<ListingImage, Integer> getDAO() {
		return (GenericDAO<ListingImage, Integer>) listingImageDao;
	}
	
	public List<ListingImage> findAll () {
		List<ListingImage> listingImages = listingImageDao.findAll();
		
		return listingImages;	
		
	}

	public ResultDTO addListingImage(ListingImageDTO listingImageDTO, RequestDTO requestDTO) {

		ListingImage listingImage = new ListingImage();

		listingImage.setListingImageId(listingImageDTO.getListingImageId());


		listingImage.setImageURL(listingImageDTO.getImageURL());


		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());

		listingImage = listingImageDao.save(listingImage);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<ListingImage> getAllListingImages(Pageable pageable) {
		return listingImageDao.findAll(pageable);
	}

	public Page<ListingImage> getAllListingImages(Specification<ListingImage> spec, Pageable pageable) {
		return listingImageDao.findAll(spec, pageable);
	}

	public ResponseEntity<ListingImagePageDTO> getListingImages(ListingImageSearchDTO listingImageSearchDTO) {
	
			Integer listingImageId = listingImageSearchDTO.getListingImageId(); 
 			String imageURL = listingImageSearchDTO.getImageURL(); 
 			String sortBy = listingImageSearchDTO.getSortBy();
			String sortOrder = listingImageSearchDTO.getSortOrder();
			String searchQuery = listingImageSearchDTO.getSearchQuery();
			Integer page = listingImageSearchDTO.getPage();
			Integer size = listingImageSearchDTO.getSize();

	        Specification<ListingImage> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, listingImageId, "listingImageId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, imageURL, "imageURL"); 
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

             cb.like(cb.lower(root.get("imageURL")), "%" + searchQuery.toLowerCase() + "%") 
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

		Page<ListingImage> listingImages = this.getAllListingImages(spec, pageable);
		
		//System.out.println(String.valueOf(listingImages.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(listingImages.getTotalPages()));
		
		List<ListingImage> listingImagesList = listingImages.getContent();
		
		ListingImageConvertCriteriaDTO convertCriteria = new ListingImageConvertCriteriaDTO();
		List<ListingImageDTO> listingImageDTOs = this.convertListingImagesToListingImageDTOs(listingImagesList,convertCriteria);
		
		ListingImagePageDTO listingImagePageDTO = new ListingImagePageDTO();
		listingImagePageDTO.setListingImages(listingImageDTOs);
		listingImagePageDTO.setTotalElements(listingImages.getTotalElements());
		return ResponseEntity.ok(listingImagePageDTO);
	}

	public List<ListingImageDTO> convertListingImagesToListingImageDTOs(List<ListingImage> listingImages, ListingImageConvertCriteriaDTO convertCriteria) {
		
		List<ListingImageDTO> listingImageDTOs = new ArrayList<ListingImageDTO>();
		
		for (ListingImage listingImage : listingImages) {
			listingImageDTOs.add(convertListingImageToListingImageDTO(listingImage,convertCriteria));
		}
		
		return listingImageDTOs;

	}
	
	public ListingImageDTO convertListingImageToListingImageDTO(ListingImage listingImage, ListingImageConvertCriteriaDTO convertCriteria) {
		
		ListingImageDTO listingImageDTO = new ListingImageDTO();
		
		listingImageDTO.setListingImageId(listingImage.getListingImageId());

	
		listingImageDTO.setImageURL(listingImage.getImageURL());

	

		
		return listingImageDTO;
	}

	public ResultDTO updateListingImage(ListingImageDTO listingImageDTO, RequestDTO requestDTO) {
		
		ListingImage listingImage = listingImageDao.getById(listingImageDTO.getListingImageId());

		listingImage.setListingImageId(ControllerUtils.setValue(listingImage.getListingImageId(), listingImageDTO.getListingImageId()));

		listingImage.setImageURL(ControllerUtils.setValue(listingImage.getImageURL(), listingImageDTO.getImageURL()));



        listingImage = listingImageDao.save(listingImage);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public ListingImageDTO getListingImageDTOById(Integer listingImageId) {
	
		ListingImage listingImage = listingImageDao.getById(listingImageId);
			
		
		ListingImageConvertCriteriaDTO convertCriteria = new ListingImageConvertCriteriaDTO();
		return(this.convertListingImageToListingImageDTO(listingImage,convertCriteria));
	}







}
