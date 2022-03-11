package com.dhasatra.multipleds.entity.va;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "va", schema = "va")
@Getter @Setter
public class VaColumnMerchantOnly
{
	@Id
	private String number;
	
	@Column(name = "createddatetime")
	private Date createdDateTime;
	
	@Column(name = "merchant")
	private Long merchantId;
	
}