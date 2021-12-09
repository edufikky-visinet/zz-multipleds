package com.dhasatra.multipleds.entity.web;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.Getter;
import lombok.Setter;

@Entity
@Table(schema = "web", name = "user")
@Getter @Setter
public class User
{
	@Id
	@Column(name = "name")
	private String name;

	@Column(name = "password")
	private String password;

	@Column(name = "type")
	private String type;

	@Column(name = "firstname")
	private String firstName;

	@Column(name = "lastname")
	private String lastName;

	@Column(name = "email")
	private String email;

	@Column(name = "nonexpired")
	private boolean nonExpired = false;

	@Column(name = "nonlocked")
	private boolean nonLocked = false;

	@Column(name = "active")
	private boolean active = false;
	
	@Column(name = "client")
	private String clientName;

}