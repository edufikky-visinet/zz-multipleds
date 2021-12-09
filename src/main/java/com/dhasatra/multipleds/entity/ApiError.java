package com.dhasatra.multipleds.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "apierror")
@Getter @Setter
public class ApiError
{
	@Id
	@Column(name = "code")
	private String code;
	
	@Column(name = "message")
	private String message;	
	
	@Column(name = "httpstatuscode")
	private Integer httpStatusCode;

}