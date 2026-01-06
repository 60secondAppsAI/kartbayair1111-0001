package com.kartbayair1111.dto;

import java.util.List;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class AvatarPageDTO {

	private Integer page = 0;
	private Long totalElements = 0L;

	private List<AvatarDTO> avatars;
}





