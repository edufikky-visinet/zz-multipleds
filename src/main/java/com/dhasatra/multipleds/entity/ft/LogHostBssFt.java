package com.dhasatra.multipleds.entity.ft;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.Getter;
import lombok.Setter;

@Entity
@Table(schema = "remit", name = "loghostbss")
@Getter @Setter
public class LogHostBssFt
{
	@Id
	private Long id;

	@Column(name = "createddatetime")
	private Date createdDateTime;

	@Column(name = "messagetype")
	private String messageType;

	@Column(name = "reqdatetime")
	private Date reqDateTime;

	@Column(name = "respdatetime")
	private Date respDateTime;
	
	@Column(name = "transaction")
	private Long transId;
	
	@Column(name = "enddatetime")
	private Date endDateTime;
	
	@Column(name = "reqqueryparam")
	private String reqQueryParam;

	@Column(name = "resphttpstatus")
	private Integer respHttpStatus;
	
	@Column(name = "respjson")
	private String respJson;

	@Column(name = "servicehttpstatus")
	private Integer serviceHttpStatus;
	
	@Column(name = "servicejson")
	private String serviceJson;
	
	@Column(name = "resperror")
	private String respError;

}