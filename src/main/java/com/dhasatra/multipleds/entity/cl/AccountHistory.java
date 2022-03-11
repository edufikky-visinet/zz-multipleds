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
@Table(schema = "cl", name = "accounthistory")
@Getter @Setter
public class AccountHistory
{   
    @Id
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
	
	@Column(name = "debit")
	private BigDecimal debit;
	
	@Column(name = "credit")
	private BigDecimal credit;
	
	@Column(name = "qristransaction")
    private Long qrisTransactionId;
	
	@Column(name = "pendingbalance")
    private boolean pendingBalance = false;
	
	@Column(name = "sumable")
    private boolean sumable = true;
	
	@Column(name = "viewable")
    private boolean viewable = true;

}