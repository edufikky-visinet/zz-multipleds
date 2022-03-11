package com.dhasatra.multipleds.entity.va;

import java.math.BigDecimal;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "transaction", schema = "va")
@Getter @Setter
public class TransactionVa
{
	@Id
	private Long id;
	
	@Column(name = "loghostid")
	private Long logHostId;
	
	@Column(name = "va")
	private String vaNumber;
	
	@Column(name = "client")
	private String clientId;
	
	@Column(name = "partner")
	private String partnerName;
	
	@Column(name = "product")
	private String productName;
	
	@Column(name = "datetime")
	private Date dateTime;
	
	@Column(name = "clientaccount")
	private String clientAccountNumber;
			
	@Column(name = "traceno")
	private String traceNo;
	
	private BigDecimal amount;
	
	@Column(name = "partnercost")
	private BigDecimal partnerCost;
	
	private BigDecimal profit;

	@Column(name = "chargeamount")
	private BigDecimal chargeAmount;
	
	private String reference;
	
	@Column(name = "businessdate")
	private Date businessDate;
	
//	@Column(name = "reversaloriid")
//	private Long reversalOriId;
	
	@Column(name = "settlementpartnerstatus")
	private Boolean settlementPartnerStatus;
	
	@Column(name = "settlementpartnerdate")
	private Date settlementPartnerDate;
	
	@Column(name = "settlementclientstatus")
	private Boolean settlementClientStatus;
	
	@Column(name = "settlementclientdate")
	private Date settlementClientDate;
	
	@Column(name = "settlementamount")
	private BigDecimal settlementAmount;
	
	@Column(name = "partnerdatetime")
	private Date partnerDateTime;
	
	@Column(name = "isreversal")
	private Boolean isReversal;
	
	@Column(name = "totalsend")
	private int totalSend = 0;
	
	@Column(name = "failed")
	private String failed;
	
	@Column(name = "completed")
	private Boolean completed;
	
	@Column(name = "onprocess")
	private Boolean onProcess;
	
	@Column(name = "clientsettlement")
	private Long clientSettlement;
	
	@Column(name = "partnersettlementhistory")
	private Long partnerSettlementHistory;
	
	@Column(name = "rebateamount")
	private BigDecimal rebateAmount = BigDecimal.ZERO;
	
	@Column(name = "pendingcredit")
	private boolean pendingCredit = false;
	
	@Column(name = "pendingbalance")
	private boolean pendingBalance = false;
	
	@Column(name = "partnerreconciliationhistory")
	private Long partnerReconciliationHistory;
	
}