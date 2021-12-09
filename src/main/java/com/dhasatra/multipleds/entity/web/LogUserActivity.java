package com.dhasatra.multipleds.entity.web;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.Getter;
import lombok.Setter;

@Entity
@Table(schema = "web", name = "loguseractivity")
@Getter @Setter
public class LogUserActivity
{	
	@Id
	private Long id;
	
	@Column(name = "user_")
    private String userName;
	
	private String type;
	
	private String action;
	
	@Column(name = "newdata")
    private String newData;
	
	@Column(name = "olddata")
    private String oldData;
	
	private String reason;
		
	@Column(name = "createddatetime")
    private Date createdDateTime;
    
}