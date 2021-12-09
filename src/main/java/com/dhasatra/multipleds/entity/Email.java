package com.dhasatra.multipleds.entity;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "email")
@Getter @Setter
public class Email
{	
	@Id
	//@GeneratedValue(strategy = GenerationType.IDENTITY) 
	// --> jangan pakai ini, karena nanti id akan diset oleh sequence table (tidak bisa diset manual / otomatis saat read data dari prod)
	@Column(name = "id")
	private Long id;
	
	@Column(name = "createddatetime")
	private Date createdDateTime;
	
	@Column(name = "recipients")
	private String recipients;
	
	@Column(name = "subject")
	private String subject;
	
	@Column(name = "body")
	private String body;
	
	@Column(name = "status")
	private String status;
	
	@Column(name = "error")
	private String error;
	
	@Column(name = "cc")
	private String cc;
	
	@Column(name = "recipientsflag")
	private String recipientsFlag;
	
}