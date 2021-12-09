package com.dhasatra.multipleds.entity.ft;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.Getter;
import lombok.Setter;

@Entity
@Table(schema = "remit", name = "recipient")
@Getter @Setter
public class Recipient
{
	@Id
	private Long id;

	@Column(name = "identitytype")
	private String identityType;

	@Column(name = "identitynumber")
	private String identityNumber;

	@Column(name = "cityregency")
	private String cityRegencyCode;

	@Column(name = "birthplace")
	private String birthPlace;

	@Column(name = "birthdate")
	private Date birthDate;

	@Column(name = "address")
	private String address;

	@Column(name = "phonenumber")
	private String phoneNumber;

}