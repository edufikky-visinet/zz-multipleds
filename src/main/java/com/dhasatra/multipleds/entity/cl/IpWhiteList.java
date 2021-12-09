package com.dhasatra.multipleds.entity.cl;

import javax.persistence.Column;
import javax.persistence.EmbeddedId;
import javax.persistence.Entity;
import javax.persistence.Table;

import lombok.Getter;
import lombok.Setter;

@Entity
@Table(schema = "cl", name = "ipwhitelist")
@Getter @Setter
public class IpWhiteList
{
	@EmbeddedId
	private IpWhiteListId id;
	
	@Column(name = "status")
	private boolean status = false;

}