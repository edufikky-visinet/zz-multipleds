package com.dhasatra.multipleds.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "country")
@Getter @Setter
public class Country
{   
    @Id
	@Column(name = "code")
	private String code;
    
    @Column(name = "name")
	private String name;
    
    @Column(name = "currencycode")
	private String currencyCode;
    
    @Column(name = "currencyname")
	private String currencyName;
    
    @Column(name = "code2digit")
	private String code2Digit;

}