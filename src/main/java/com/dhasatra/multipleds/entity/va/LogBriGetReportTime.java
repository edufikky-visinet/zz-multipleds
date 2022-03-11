package com.dhasatra.multipleds.entity.va;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "logbrigetreporttime", schema = "va")
@Getter @Setter
public class LogBriGetReportTime 
{	
	@Id
	private Long id;
	
	private String token;
	
	private String timestamp;
	
	private String signature;

	@Column(name = "reqdatetime")
	private Date reqDateTime;
	
	@Column(name = "reqpathparam")
	private String reqPathParam;
	
	@Column(name = "respdatetime")
	private Date respDateTime;
	
	@Column(name = "resphttpstatus")
	private Integer respHttpStatus;

	@Column(name = "respbodyraw")
	private String respBodyRaw;
	
	private String status;
	
	@Column(name = "getreporttimeid")
	private long getReporttTimeId;
	
}