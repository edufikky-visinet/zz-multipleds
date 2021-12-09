package com.dhasatra.multipleds.entity.cl;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.Getter;
import lombok.Setter;

@Entity
@Table(schema = "cl", name = "account")
@Getter @Setter
public class Account
{		
	@Id
	@Column(name = "number")
	private String number;
		
    @Column(name = "name")
    private String name;
    
	@Column(name = "currencycountry")
    private String countryCode;
    
    @Column(name = "createdby")
    private String createdBy;
    
    @Column(name = "createddate")
    private Date createdDate;
    
    @Column(name = "modifiedby")
    private String modifiedBy;
    
    @Column(name = "modifieddate")
    private Date modifiedDate;
    
	@Column(name = "client")
    private String clientId;
    
    @Column(name = "type")
    private String type;
        
    @Column(name = "active")
    private boolean active = Boolean.FALSE;

}