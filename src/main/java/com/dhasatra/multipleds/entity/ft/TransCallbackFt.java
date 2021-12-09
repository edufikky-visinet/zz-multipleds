package com.dhasatra.multipleds.entity.ft;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.Getter;
import lombok.Setter;

@Entity
@Table(schema = "remit", name = "transcallback")
@Getter @Setter
public class TransCallbackFt
{
    @Id
	private Long id;
	
	@Column(name = "transid")
	private Long transId;
	
	@Column(name = "createddatetime")
	private Date createdDateTime;
	
	@Column(name = "retry")
	private int retry;
	
	@Column(name = "status")
	private String status;
	
	@Column(name = "temptransstatus")
	private String tempTransStatus;
	
	@Column(name = "logs")
	private String logs;
	
	@Column(name = "resendsuccesscallback")
	private boolean resendSuccessCallback;
	
	@Column(name = "logs2")
	private String logs2;
	
	@Column(name = "settletrxsuspect")
	private boolean settleTrxSuspect;
	
}