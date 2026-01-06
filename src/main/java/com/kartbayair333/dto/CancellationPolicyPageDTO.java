package com.kartbayair333.dto;

import java.util.List;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class CancellationPolicyPageDTO {

	private Integer page = 0;
	private Long totalElements = 0L;

	private List<CancellationPolicyDTO> cancellationPolicys;
}





