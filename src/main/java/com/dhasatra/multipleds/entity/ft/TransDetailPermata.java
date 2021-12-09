package com.dhasatra.multipleds.entity.ft;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.Getter;
import lombok.Setter;

@Entity
@Table(schema = "remit", name = "transdetailpermata")
@Getter @Setter
public class TransDetailPermata
{	
	@Id
	@Column(name = "transid")
	private Long transId;
	
	@Column(name = "custrefid")
	private String custRefId;
	
	@Column(name = "trxrefno")
	private String trxRefNo;
	
}