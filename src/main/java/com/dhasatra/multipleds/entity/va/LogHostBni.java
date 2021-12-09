package com.dhasatra.multipleds.entity.va;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "loghostbni", schema = "va")
@Getter @Setter
public class LogHostBni
{	
	@Id
	private Long id;
	
	@Column(name = "createddatetime")
	private Date createdDateTime;
	
	@Column(name = "messagetype")
	private String messageType;
	
	@Column(name = "reqdatetime")
	private Date reqDateTime;
	
	private String request;
	
	@Column(name = "respdatetime")
	private Date respDateTime;
	
	private String response;
	
	@Column(name = "requesthash")
	private String requestHash;
	
	@Column(name = "responsehash")
	private String responseHash;
		
	@Column(name = "reqjsonraw")
	private String reqJsonRaw;

	@Column(name = "reqjsonhash")
	private String reqJsonHash;
	
	@Column(name = "resphttpstatus")
	private Integer respHttpStatus;

	@Column(name = "respjsonraw")
	private String respJsonRaw;
	
	@Column(name = "respjsonhash")
	private String respJsonHash;
	
	private String status;
	
}