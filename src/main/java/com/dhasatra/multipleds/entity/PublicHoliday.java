package com.dhasatra.multipleds.entity;

import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "publicholiday")
@Getter @Setter
public class PublicHoliday
{
	@Id
	private Date date;

}