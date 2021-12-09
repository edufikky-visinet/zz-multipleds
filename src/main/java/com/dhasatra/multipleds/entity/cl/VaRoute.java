package com.dhasatra.multipleds.entity.cl;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "varoute", schema = "cl")
@Getter @Setter
public class VaRoute 
{
	@Id
	private Long id;
	
	@Column(name = "client")
	private String clientId;
	
	@Column(name = "paramname")
	private String paramName;
	
	@Column(name = "partner")
	private String partnerName;
	
	@Column(name = "createddatetime")
	private Date createdDateTime;

}