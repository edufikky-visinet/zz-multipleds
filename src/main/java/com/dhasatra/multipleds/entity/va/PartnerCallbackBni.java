package com.dhasatra.multipleds.entity.va;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "partnercallbackbni", schema = "va")
@Getter @Setter
public class PartnerCallbackBni
{	
	@Id
	private Long id;
	
	@Column(name = "reqdatetime")
	private Date reqDateTime;
	
	@Column(name = "reqjsonhash")
	private String reqJsonHash;
	
	@Column(name = "reqjsonraw")
	private String reqJsonRaw;
	
	@Column(name = "respdatetime")
	private Date respDateTime;
	
	@Column(name = "respjsonraw")
	private String respJsonRaw;
	
	private String error;
	
	private String status;
	
	@Column(name = "transaction")
	private Long transId;

}