package com.dhasatra.multipleds.entity.va;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.Getter;
import lombok.Setter;

@Entity
@Table(schema = "va", name = "transcallback")
@Getter @Setter
public class TransCallbackVa
{	
    @Id
	@Column(name = "transid")
	private Long transId;
	
	@Column(name = "createddatetime")
	private Date createdDateTime;
	
	@Column(name = "retry")
	private int retry;
	
	@Column(name = "status")
	private String status;
	
	@Column(name = "logs")
	private String logs;
	
	@Column(name = "resendsuccesscallback")
	private boolean resendSuccessCallback;
	
	@Column(name = "logs2")
	private String logs2;
	
}