package com.dhasatra.multipleds.entity.cl;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.Getter;
import lombok.Setter;

@Entity
@Table(schema = "cl", name = "callback")
@Getter @Setter
public class Callback
{    
	@Id
	@Column(name = "client")
	private String clientId;
	
	@Column(name = "remitcallbackurl")
	private String remitCallbackUrl;
	
	@Column(name = "sharedkey")
	private String sharedKey;
	
	@Column(name = "vacallbackurl")
	private String vaCallbackUrl;
	
}