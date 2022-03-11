package com.dhasatra.multipleds.entity.va;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "merchant", schema = "va")
@Getter @Setter
public class Merchant 
{
	@Id
	private Long id;
	
	@Column(name = "merchantid")
	private String merchantId;
	
	private String name;
	
	@Column(name = "client")
	private String clientId;
		
	private boolean active = false;

}