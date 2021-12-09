package com.dhasatra.multipleds.entity.ft;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.Getter;
import lombok.Setter;

@Entity
@Table(schema = "remit", name = "bankpermata")
@Getter @Setter
public class BankPermata
{
	@Id
	private String code;
	
	@Column(name = "name")
	private String name;
	
	@Column(name = "createdby")
	private String createdBy;
	
	@Column(name = "createddate")
	private Date createdDate;
	
	@Column(name = "modifiedby")
	private String modifiedBy;
	
	@Column(name = "modifieddate")
	private Date modifiedDate;
	
	@Column(name = "bank")
	private String bankCode;
	
	private boolean llg = false;
	private boolean rtgs = false;
	private boolean online = false;
	
}