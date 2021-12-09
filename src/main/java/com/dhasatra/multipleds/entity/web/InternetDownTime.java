package com.dhasatra.multipleds.entity.web;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.Getter;
import lombok.Setter;

@Entity
@Table(schema = "web", name = "internetdowntime")
@Getter @Setter
public class InternetDownTime
{   
	@Id
	@Column(name = "datetime")
	private Date dateTime;
	
	@Column(name = "duration")
    private Integer duration;
	
}