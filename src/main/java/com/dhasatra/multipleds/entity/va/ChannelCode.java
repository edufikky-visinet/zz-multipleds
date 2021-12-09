package com.dhasatra.multipleds.entity.va;

import javax.persistence.EmbeddedId;
import javax.persistence.Entity;
import javax.persistence.Table;

import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "channelcode", schema = "va")
@Getter @Setter
public class ChannelCode 
{
	@EmbeddedId
	private ChannelCodeId id;
	
	private String name;

}