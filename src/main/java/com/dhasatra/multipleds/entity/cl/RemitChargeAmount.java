package com.dhasatra.multipleds.entity.cl;

import java.math.BigDecimal;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.Getter;
import lombok.Setter;

@Entity
@Table(schema = "cl", name = "remitchargeamount")
@Getter @Setter
public class RemitChargeAmount
{   
    @Id
	private Long id;
    
    @Column(name = "client")
	private String clientId;
    
	@Column(name = "product")
	private String productName;
        
	@Column(name = "chargeamount")
    private BigDecimal chargeAmount;
    
    @Column(name = "minamount")
    private BigDecimal minAmount;
    
    @Column(name = "maxamount")
    private BigDecimal maxAmount;
    
    @Column(name = "feetype")
    private String feeType;
    
	@Column(name = "currencycountry")
    private String currencyCountryCode;
    
    @Column(name = "decimalscale")
    private Integer decimalScale;
    
    @Column(name = "roundingmode")
    private Integer roundingMode;
    
    @Column(name = "active")
    private boolean active = false;
    
    @Column(name = "startingtime")
    private Date startingTime;
    
    @Column(name = "rebateamount")
    private BigDecimal rebateAmount = BigDecimal.ZERO;

}