package com.dhasatra.multipleds.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "product")
@Getter @Setter
public class Product
{   
	@Id
	@Column(name = "name")
	private String name;
	
	@Column(name = "active")
    private boolean active = Boolean.FALSE;
	
    @Column(name = "paramname")
    private String paramName;
    
    @Column(name = "accounthistorylabel")
    private String accountHistoryLabel;
    
}