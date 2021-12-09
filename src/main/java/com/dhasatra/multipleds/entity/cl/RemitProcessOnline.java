package com.dhasatra.multipleds.entity.cl;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.Getter;
import lombok.Setter;

@Entity
@Table(schema = "cl", name = "remitprocessonline")
@Getter @Setter
public class RemitProcessOnline
{
	@Id
	@Column(name = "client")
	private String clientId;
	
	@Column(name = "processsetting")
    private String processSettingName;
    
	@Column(name = "updateddatetime")
	private Date updatedDateTime;

}