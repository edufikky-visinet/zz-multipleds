package com.dhasatra.multipleds.entity.va;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "customer", schema = "va")
@Getter @Setter
public class Customer 
{
	@Id
	//@GeneratedValue(strategy = GenerationType.IDENTITY) --> bikin gak bisa manual setId untuk insert
	private Long id;
	
	private String name;
	
	private String email;
	
	private String phone;
	
	private String address;

}