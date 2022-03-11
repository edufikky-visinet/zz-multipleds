package com.dhasatra.multipleds.entity.ft;

import java.math.BigDecimal;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.Getter;
import lombok.Setter;

@Entity
@Table(schema = "remit", name = "transaction")
@Getter @Setter
public class TransactionFt
{	    
	@Id
	private Long id;
	
//	@Column(name = "logclient")
//	private Long logClientId;
	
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
	
	@Column(name = "clienttransreference")
	private String clientTransReference;
	
	@Column(name = "bank")
	private String bankCode;
	
	@Column(name = "recipientaccountnumber")
	private String recipientAccountNumber;
	
	@Column(name = "recipientaccountname")
	private String recipientAccountName;
	
	@Column(name = "amount")
	private BigDecimal amount;
	
	@Column(name = "remark")
	private String remark;
	
	@Column(name = "status")
	private String status;
	
	@Column(name = "partnercost")
	private BigDecimal partnerCost;
	
	@Column(name = "profit")
	private BigDecimal profit;
	
	@Column(name = "sender")
	private Long senderId;
	
	@Column(name = "recipient")
	private Long recipientId;
	
	@Column(name = "chargeamount")
	private BigDecimal chargeAmount;	
	
	@Column(name = "failedcode")
	private String failedCode;	
	
	@Column(name = "terminaltype")
	private String terminalType;
	
	@Column(name = "processindex")
	private Integer processIndex;
	
	@Column(name = "lastroute")
	private String lastRoute;
	
	@Column(name = "routelog")
	private String routeLog;
	
	@Column(name = "processingstatus")
	private String processingStatus;
	
	@Column(name = "isdebiterror")
	private boolean isDebitError = false;
	
	@Column(name = "settledfailedmsg")
	private String settledFailedMsg;
	
	@Column(name = "rebateamount")
	private BigDecimal rebateAmount = BigDecimal.ZERO;
	
	@Column(name = "recipientnamebank")
	private String recipientNameBank;
	
}