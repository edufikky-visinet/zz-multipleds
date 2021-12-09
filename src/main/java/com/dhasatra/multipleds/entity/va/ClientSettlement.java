package com.dhasatra.multipleds.entity.va;

import java.math.BigDecimal;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name = "clientsettlement", schema = "va")
@Getter @Setter
@ToString
public class ClientSettlement
{
	@Id
	private Long id;
	
	@Column(name = "reference")
	private String reference;
	
	@Column(name = "description")
	private String description;
	
	@Column(name = "client")
	private String clientId;
	
	@Column(name = "clientaccount")
	private String clientAccountNumber;
	
	@Column(name = "createddatetime")
	private Date createdDateTime;
	
	@Column(name = "createdby")
	private String createdBy;
	
	@Column(name = "startdaterange")
	private Date startDateRange;
	
	@Column(name = "enddaterange")
	private Date endDateRange;
	
	@Column(name = "totaltransaction")
	private int totalTransaction;
	
	@Column(name = "totalamount")
	private BigDecimal totalAmount;
	
	@Column(name = "settlementamount")
	private BigDecimal settlementAmount;
	
	@Column(name = "chargeamount")
	private BigDecimal chargeAmount;
	
	@Column(name = "requestby")
	private String requestBy;
	
	@Column(name = "requestdatetime")
	private Date requestDateTime;

}