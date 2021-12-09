package com.dhasatra.multipleds.entity.cl;

import java.math.BigDecimal;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "config", schema = "cl")
@Getter @Setter
public class Config
{   
	@Id
	@Column(name = "name")
	private String name;
	
	@Column(name = "client")
    private String clientId;
    
	@Column(name = "partnerproduct")
    private String partnerProductName;
	    
    private boolean active = false;
    
    @Column(name = "chargeamount")
    private BigDecimal chargeAmount;
    
    @Column(name = "rebateamount")
    private BigDecimal rebateAmount = BigDecimal.ZERO;

}