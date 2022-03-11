package com.dhasatra.multipleds.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "partner")
@Getter @Setter
public class Partner 
{	
	@Id
	private String name;
	
	private boolean status = Boolean.FALSE;
	
	@Column(name = "paramname")
	private String paramName;
	
	@Column(name = "vaholdperiod")
	private int vaHoldPeriod;
	
	@Column(name = "shortname")
	private String shortName;
		
	private String type;
	
	@Column(name = "shortnameops")
	private String shortNameOps;
	
	@Column(name = "shortnameclient")
	private String shortNameClient;
    
    @Column(name = "pendingcredit")
	private boolean pendingCredit = false;
	 
	@Column(name = "pendingbalance")
	private boolean pendingBalance = false;
	
}