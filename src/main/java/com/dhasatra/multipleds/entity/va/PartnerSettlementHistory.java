package com.dhasatra.multipleds.entity.va;

import java.math.BigDecimal;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import org.springframework.format.annotation.DateTimeFormat;

import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "partnersettlementhistory", schema = "va")
@Getter @Setter
public class PartnerSettlementHistory
{
	@Id
	private Long id;
	
	@Column(name = "reference")
	private String reference;
	
	@Column(name = "description")
	private String description;
	
	@Column(name = "partner")
	private String partnerName;
	
	@Column(name = "createddatetime")
	private Date createdDatetime;
	
	@Column(name = "createdby")
	private String createdBy;
	
	@Column(name = "startdaterange")	@DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
	private Date startDateRange;
	
	@Column(name = "enddaterange")
	@DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
	private Date endDateRange;
	
	@Column(name = "totaltransaction")
	private int totalTransaction;
	
	@Column(name = "totalamount")
	private BigDecimal totalAmount;

}