package com.dhasatra.multipleds.entity.va;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "deliverychannelcodepermata", schema = "va")
@Getter @Setter
public class DeliveryChannelCodePermata 
{
	@Id
	private String id;
	
	private String description;

}