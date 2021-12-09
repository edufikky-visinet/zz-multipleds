package com.dhasatra.multipleds.entity;

import java.math.BigDecimal;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.Getter;
import lombok.Setter;

@Entity
@Table(schema = "cl", name = "accounthistory") 
@Getter @Setter
public class AccountHistory
{
	public static final String POSITION_DEBIT		= "debit";
	public static final String POSITION_CREDIT	    = "credit";
    
    @Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
    
    @Column(name = "account")
    private String accountNumber;
	
	@Column(name = "createdby")
    private String createdBy;
	
	@Column(name = "createddatetime")
    private Date createdDateTime;
	
	@Column(name = "description")
    private String description;
	
	@Column(name = "reference")
    private String reference;
	
	@Column(name = "position")
    private String position;
	
	@Column(name = "amount")
    private BigDecimal amount;
	
	@Column(name = "remittransaction")
    private Long remitTransactionId;
	
	@Column(name = "vatransaction")
    private Long vaTransactionId;
	
	@Column(name = "balance")
	private BigDecimal balance;
	
	@Column(name = "credit")
	private BigDecimal credit;
	
	@Column(name = "debit")
	private BigDecimal debit;

}