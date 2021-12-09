package com.dhasatra.multipleds.entity.va;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "partnerregistrationvabniplink", schema = "va")
@Getter @Setter
public class PartnerRegistrationVaBniPlink
{	
	@Id
	private Long id;
	
	@Column(name = "createddatetime")
	private Date createdDateTime;
	
	@Column(name = "reqdatetime")
	private Date reqDateTime;
	
	@Column(name = "respdatetime")
	private Date respDateTime;
	
	@Column(name = "reqjsonraw")
	private String reqJsonRaw;

	@Column(name = "respjsonraw")
	private String respJsonRaw;
	
	private String status;
	
	@Column(name = "apierror")
	private String apiErrorCode;
	
}