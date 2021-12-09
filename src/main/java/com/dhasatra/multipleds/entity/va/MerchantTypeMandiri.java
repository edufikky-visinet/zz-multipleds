package com.dhasatra.multipleds.entity.va;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "merchanttypemandiri", schema = "va")
@Getter @Setter
public class MerchantTypeMandiri 
{
	@Id
	private String type;
	
	@Column(name = "description")
	private String description;

}