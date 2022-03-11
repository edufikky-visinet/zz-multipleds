package com.dhasatra.multipleds.entity.va;

import java.math.BigDecimal;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "partnerreconciliationhistory", schema = "va")
@Getter @Setter
public class PartnerReconciliationHistory 
{
	@Id
	private Long id;
	
	@Column(name = "partner")
	private String partnerName;
	
	@Column(name = "createdby")
	private String createdBy;
	
	@Column(name = "createddatetime")
	private Date createdDatetime;
	
	@Column(name = "starttransactiondate")
	private Date startTransactionDate;
	
	@Column(name = "endtransactiondate")
	private Date endTransactionDate;
	
	@Column(name = "filename")
	private String fileName;
	
	@Column(name = "totalfilerecord")
	private Integer totalFileRecord;
	
	@Column(name = "totaldbrecord")
	private Integer totalDbRecord;
	
	@Column(name = "totalsettlerecord")
	private Integer totalSettleRecord;
	
	@Column(name = "totalsuspectfilerecord")
	private Integer totalSuspectFileRecord;
	
	@Column(name = "totalsuspectdbrecord")
	private Integer totalSuspectDbRecord;
	
	@Column(name = "totalfileamount")
	private BigDecimal totalFileAmount;
	
	@Column(name = "totaldbamount")
	private BigDecimal totalDbAmount;
	
	@Column(name = "totalsettleamount")
	private BigDecimal totalSettleAmount;
	
	@Column(name = "totalsuspectfileamount")
	private BigDecimal totalSuspectFileAmount;
	
	@Column(name = "totalsuspectdbamount")
	private BigDecimal totalSuspectDBAmount;
	
	@Column(name = "filejsondata")
	private String fileJsonData;
	
	@Column(name = "errorjsondata")
	private String errorJsonData;
	
	@Column(name = "suspectjsonfiledata")
	private String suspectJsonFileData;
	
	@Column(name = "suspectjsondbdata")
	private String suspectJsonDbData;
	
	@Column(name = "status")
	private String status = "onprocess";

}