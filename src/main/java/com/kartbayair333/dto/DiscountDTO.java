package com.kartbayair333.dto;

import java.util.List;
import java.util.Date;
import java.sql.Timestamp;
import java.time.Year;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class DiscountDTO {

	private Integer discountId;

	private String name;

	private double percentage;

	private Date validUntil;






}
