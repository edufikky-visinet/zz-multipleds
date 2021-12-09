package com.dhasatra.multipleds.entity.ft;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.Getter;
import lombok.Setter;

@Entity
@Table(schema = "remit", name = "transdetailbss")
@Getter @Setter
public class TransDetailBss
{	
	@Id
	@Column(name = "transid")
	private Long transId;
	
	@Column(name = "datetime")
	private String dateTime;
	
	@Column(name = "refno")
	private String refNo;
	
}