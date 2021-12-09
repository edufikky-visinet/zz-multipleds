package com.dhasatra.multipleds.entity.cl;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "client", schema = "cl")
@Getter @Setter
public class Client 
{	
	@Id
	private String id;
	
	private String name;
	
	@Column(name = "country")
	private String countryCode;
	
	@Column(name = "address")
	private String address;
	
	@Column(name = "city")
	private String city;
	
	@Column(name = "phone")
	private String phone;
	
	@Column(name = "fax")
	private String fax;
	
	@Column(name = "contactperson")
	private String contactPerson;
	
	@Column(name = "email")
	private String email;
	
	private boolean active = Boolean.FALSE;
	
	@Column(name = "secret")
	private String secret;
	
	@Column(name = "resourceids")
	private String resourceIds;
	
	@Column(name = "authorizedgranttypes")
	private String authorizedGrantTypes;
	
	@Column(name = "accesstokenvalidityseconds")
	private Integer accessTokenValiditySeconds;
	
	@Column(name = "scope")
	private String scope;
	
	@Column(name = "vausemerchant")
	private boolean vaUseMerchant = false;
	
	@Column(name = "type")
	private String type;
	
	@Column(name = "vasettlementtype")
	private String vaSettlementType;
	
	@Column(name = "no")
	private int no;
	
	@Column(name = "vausemid")
	private boolean vaUseMid = false;
	
	@Column(name = "nmthreshold")
	private int nmThreshold;
	
}