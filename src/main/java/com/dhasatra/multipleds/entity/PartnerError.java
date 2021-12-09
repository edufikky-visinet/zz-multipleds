package com.dhasatra.multipleds.entity;

import javax.persistence.Column;
import javax.persistence.EmbeddedId;
import javax.persistence.Entity;
import javax.persistence.Table;

import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "partnererror")
@Getter @Setter
public class PartnerError
{	
	@EmbeddedId
	private PartnerErrorId id;
	
	@Column(name = "message")
    private String message;
	
	@Column(name = "apierror")
    private String apiErrorCode;
	
	@Column(name = "type")
	private String type;

}