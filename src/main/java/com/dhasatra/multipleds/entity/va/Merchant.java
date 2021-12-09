package com.dhasatra.multipleds.entity.va;

import javax.persistence.EmbeddedId;
import javax.persistence.Entity;
import javax.persistence.Table;

import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "merchant", schema = "va")
@Getter @Setter
public class Merchant 
{	
	@EmbeddedId
	private MerchantId id;
	
	private String name;
	
	private boolean active;

}