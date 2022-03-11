package com.dhasatra.multipleds.entity.va;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name = "brireporttime", schema = "va")
@Getter @Setter
@ToString
public class BriReportTime
{
	@Id
	private long id;
    
    @Column(name = "trxid")
	private String trxId;
    
    @Column(name = "brivano")
	private String briVaNo;
	
    @Column(name = "custcode")
	private String custCode;
	
	private String name;
	
	private String description;
	
	private String channel;
	
    @Column(name = "tellerid")
	private String tellerId;
	
    @Column(name = "accountno")
	private String accountNo;
	
	private String amount;
	
    @Column(name = "paymentdate")
	private String paymentDate;
    
    private String error;
    
    @Column(name = "getreporttimeid")
	private long getReportTimeId;
	
	@Column(name = "transid")
    private Long transVaId;
	
	private Boolean valid;
	
}