package com.dhasatra.multipleds.entity.ft;

import java.math.BigDecimal;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.Getter;
import lombok.Setter;

@Entity
@Table(schema = "remit", name = "partnercallbackmidtrans")
@Getter @Setter
public class PartnerCallbackMidtrans
{
	@Id
	private Long id;

	@Column(name = "datetime")
	private Date dateTime;

	@Column(name = "irissignature")
	private String irisSignature;
	
	@Column(name = "jsonpayload")
	private String jsonPayload;
	
	@Column(name = "referenceno")
	private String referenceNo;
	
	@Column(name = "amount")
	private BigDecimal amount;
	
	@Column(name = "status")
	private String status;
	
	@Column(name = "updatedat")
	private Date updatedAt;
	
	@Column(name = "transid")
	private Long transId;
	
	@Column(name = "successupdatedtrans")
	private boolean successUpdatedTrans;

	@Column(name = "respdatetime")
	private Date respDateTime;
	
	@Column(name = "resphttpstatus")
	private Integer respHttpStatus;
	
	@Column(name = "respjson")
	private String respJson;

}