package com.dhasatra.multipleds.entity.ft;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.Getter;
import lombok.Setter;

@Entity
@Table(schema = "remit", name = "transdetailmidtrans")
@Getter @Setter
public class TransDetailMidtrans
{	
	@Id
	@Column(name = "transid")
	private Long transId;
	
	@Column(name = "referenceno")
	private String referenceNo;
	
	@Column(name = "status")
	private String status;
	
	@Column(name = "notifdatetime")
	private Date notifDateTime;
	
}