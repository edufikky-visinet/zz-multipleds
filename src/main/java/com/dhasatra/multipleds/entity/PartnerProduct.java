package com.dhasatra.multipleds.entity;

import java.math.BigDecimal;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "partnerproduct")
@Getter @Setter
public class PartnerProduct 
{	
	@Id
	private String name;
	
	@Column(name = "partner")
	private String partnerName;
	
	@Column(name = "product")
	private String productName;
	
	private boolean active = Boolean.FALSE;
	
	@Column(name = "partnercost")
	private BigDecimal partnerCost;
	
	@Column(name = "costtype")
	private String costType;

}