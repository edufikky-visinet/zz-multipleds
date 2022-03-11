package com.dhasatra.multipleds.entity.ft;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.Getter;
import lombok.Setter;

@Entity
@Table(schema = "remit", name = "logclient")
@Getter @Setter
public class LogClientFt
{	
	@Id
	private Long id;
	
	@Column(name = "client")
	private String clientId;
	
	@Column(name = "reqdatetime")
	private Date reqDateTime;
	
	@Column(name = "respdatetime")
	private Date respDatetime;
	
	@Column(name = "apitype")
	private String apiType;
	
	@Column(name = "reqpathparam")
	private String reqPathParam;
	
	@Column(name = "reqjson")
	private String reqJson;
	
	@Column(name = "resphttpstatus")
	private Integer respHttpStatus;
	
	@Column(name = "respjson")
	private String respJson;
	
	@Column(name = "transid")
	private Long transId;
	
    @Column(name = "bank")
	private String bank;
	
	@Column(name = "accno")
	private String accNo;
	
	@Column(name = "accnameclient")
	private String accNameClient;
	
	@Column(name = "accnamebank")
	private String accNameBank;
    
    @Column(name = "similarity")
	private Double similarity;
    
    @Column(name = "nmthreshold")
	private Integer nmThreshold;
	
    @Column(name = "partnerinquiry")
	private String partnerNameInquiry;
    
    @Column(name = "resptime")
	private Long respTime;
    
}