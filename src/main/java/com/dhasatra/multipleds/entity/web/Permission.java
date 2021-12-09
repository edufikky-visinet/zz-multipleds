package com.dhasatra.multipleds.entity.web;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.Getter;
import lombok.Setter;

@Entity
@Table(schema = "web", name = "permission")
@Getter @Setter
public class Permission
{	
	@Id
	@Column(name = "label")
    private String label;
	
	@Column(name = "url")
    private String url;
	
	@Column(name = "category")
    private String category;
	
	@Column(name = "index")
    private int index;
	
	@Column(name = "active")
    private boolean active = false;
	
	@Column(name = "createddate")
    private Date createdDate;
    
    @Column(name = "createdby")
    private String createdBy;
    
    @Column(name = "modifieddate")
    private Date modifiedDate;
    
    @Column(name = "modifiedby")
    private String modifiedBy;

}