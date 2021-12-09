package com.dhasatra.multipleds.entity.web;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.Getter;
import lombok.Setter;

@Entity
@Table(schema = "web", name = "menu")
@Getter @Setter
public class Menu
{	
	@Id
	@Column(name = "name")
	private String name;
		
    @Column(name = "level")
    private int level;
    
	@Column(name = "parent")
    private String parentName;
    
    @Column(name = "index")
    private int index;
    
    @Column(name = "htmlicon")
    private String htmlIcon;
    
    @Column(name = "label")
    private String label;
    
    @Column(name = "category")
    private String category;
    
    @Column(name = "type")
    private String type;
    
    @Column(name = "active")
    private boolean active = false;
    
    @Column(name = "createdby")
    private String createdBy;
    
    @Column(name = "createddate")
    private Date createdDate;
    
    @Column(name = "modifiedby")
    private String modifiedBy;
    
    @Column(name = "modifieddate")
    private Date modifiedDate;
    
	@Column(name = "permission")
    private String permissionLabel;

}