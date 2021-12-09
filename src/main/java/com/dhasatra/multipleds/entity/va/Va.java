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
@Table(name = "va", schema = "va")
@Getter @Setter
public class Va
{
	@Id
	private String number;
	
	@Column(name = "createddatetime")
	private Date createdDateTime;
	
	@Column(name = "client")
	private String clientId;
	
	@Column(name = "partner")
	private String partnerName;
	
	@Column(name = "product")
	private String productName;
	
	private BigDecimal amount;
	
	private String status;
	
	@Column(name = "expireddatetime")
	private Date expiredDateTime;
	
	private boolean disabled = Boolean.FALSE;
	
	@Column(name = "customer")
	private Long customerId;
	
	@Column(name = "merchant")
	private String merchantId;
	
	@Column(name = "clientaccount")
	private String accountNumber;
	
	@Column(name = "clientreference")
	private String clientReference;
	
	@Column(name = "bankreference")
	private String bankReference;
	
}