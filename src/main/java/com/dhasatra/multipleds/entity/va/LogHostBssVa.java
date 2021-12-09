package com.dhasatra.multipleds.entity.va;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.Getter;
import lombok.Setter;

@Entity
@Table(schema = "va", name = "loghostbss")
@Getter @Setter
public class LogHostBssVa
{
	@Id
	private Long id;
	
	@Column(name = "messagetype")
	private String messageType;
	
	@Column(name = "reqdatetime")
	private Date reqDateTime;
	
	@Column(name = "respdatetime")
	private Date respDateTime;
	
	@Column(name = "reqqueryparam")
	private String reqQueryParam;

	@Column(name = "respjsonraw")
	private String respJsonRaw;
	
	@Column(name = "error")
	private String error;
	
	@Column(name = "status")
	private String status;
	
	@Column(name = "createddatetime")
	private Date createdDateTime;
	
	@Column(name = "transaction")
	private Long transId;

}