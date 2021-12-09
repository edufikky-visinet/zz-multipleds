package com.dhasatra.multipleds.entity.ft;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.Getter;
import lombok.Setter;

@Entity
@Table(schema = "remit", name = "cityregency")
@Getter @Setter
public class CityRegency
{   
    @Id
	@Column(name = "code")
	private String code;
    
    @Column(name = "name")
	private String name;
    
    @Column(name = "province")
	private String provinceCode;
	
	@Column(name = "createdby")
	private String createdBy;
	
	@Column(name = "modifiedby")
	private String modifiedBy;
	
	@Column(name = "createddate")
	private Date createdDate;
	
	@Column(name = "modifieddate")
	private Date modifiedDate;
    
    @Column(name = "active")
	private boolean active = false;

}