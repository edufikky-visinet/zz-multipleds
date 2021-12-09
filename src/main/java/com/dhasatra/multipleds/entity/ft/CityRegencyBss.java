package com.dhasatra.multipleds.entity.ft;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.Getter;
import lombok.Setter;

@Entity
@Table(schema = "remit", name = "cityregencybss")
@Getter @Setter
public class CityRegencyBss
{    
	@Id
	@Column(name = "code")
	private String code;
    
    @Column(name = "name")
	private String name;
    
    @Column(name = "cityarea")
	private String cityArea;
	
	@Column(name = "cityregency")
	private String cityRegencyCode;

}