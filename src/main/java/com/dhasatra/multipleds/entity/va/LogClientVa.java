package com.dhasatra.multipleds.entity.va;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "logclient", schema = "va")
@Getter @Setter
public class LogClientVa 
{
	@Id
	private Long id;
	
	@Column(name = "client")
	private String clientId;
	
	@Column(name = "partner")
	private String partnerName;
	
	@Column(name = "product")
	private String productName;
	
	@Column(name = "reqdatetime")
	private Date reqDateTime;
	
	private String request;
	
	@Column(name = "respdatetime")
	private Date respDateTime;
	
	private String response;
	
	@Column(name = "apitype")
	private String apiType;
	
	@Column(name = "reqpathparam")
	private String reqPathParam;
	
	@Column(name = "reqjson")
	private String reqJson;
	
	@Column(name = "resphttpstatus")
	private Integer respHttpStatus;
	
	@Column(name = "respjson")
	private String respJson;
	
	@Column(name = "va")
	private String vaNumber;
	
	@Column(name = "resptime")
	private Long respTime;
	
}