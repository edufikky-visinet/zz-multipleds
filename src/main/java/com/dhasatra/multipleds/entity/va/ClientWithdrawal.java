package com.dhasatra.multipleds.entity.va;

import java.math.BigDecimal;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "clientwithdrawal", schema = "va")
@Getter @Setter
public class ClientWithdrawal 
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
	
	@Column(name = "availablebalance")
	private BigDecimal availableBalance;
	
	@Column(name = "settlementamount")
	private BigDecimal settlementAmount;
	
	@Column(name = "remainingbalance")
	private BigDecimal remainingBalance;
	
	@Column(name = "chargeamount")
	private BigDecimal chargeAmount;
	
	@Column(name = "requestby")
	private String requestBy;
	
	@Column(name = "requestdatetime")
	private Date requestDateTime;

}