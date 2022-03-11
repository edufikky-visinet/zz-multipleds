package com.dhasatra.multipleds.entity.va;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name = "brigetreporttime", schema = "va")
@Getter @Setter
@ToString
public class BriGetReportTime
{	
	@Id
	private Long id;
    
    @Column(name = "createddatetime")
	private Date createdDateTime;
    
    private int count = 0;
    
    @Column(name = "brivano")
    private String brivaNo;
    
    @Column(name = "startdatetime")
	private Date startDateTime;
	
    @Column(name = "enddatetime")
	private Date endDateTime;
    
    private boolean found = false;
    
    private String status;
	
	@Column(name = "countvalid")
    private int countValid = 0;
	
	@Column(name = "countnotvalid")
	private int countNotValid = 0;

}