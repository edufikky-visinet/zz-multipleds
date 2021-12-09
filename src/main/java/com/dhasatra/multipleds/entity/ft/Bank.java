package com.dhasatra.multipleds.entity.ft;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.Getter;
import lombok.Setter;

@Entity
@Table(schema = "remit", name = "bank")
@Getter @Setter
public class Bank
{   
	@Id
	@Column(name = "code")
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
	
	@Column(name = "shortname")
	private String shortName;
	
	@Column(name = "active")
    private boolean active = false;
	
}