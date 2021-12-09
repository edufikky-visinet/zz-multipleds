package com.dhasatra.multipleds.entity.web;

import javax.persistence.Column;
import javax.persistence.EmbeddedId;
import javax.persistence.Entity;
import javax.persistence.Table;

import lombok.Getter;
import lombok.Setter;

@Entity
@Table(schema = "web", name = "userpermission")
@Getter @Setter
public class UserPermission
{		
	@EmbeddedId
	private UserPermissionId id;
	
	@Column(name = "active")
	private boolean active = false;

}