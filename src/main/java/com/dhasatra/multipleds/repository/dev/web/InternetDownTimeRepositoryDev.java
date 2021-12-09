package com.dhasatra.multipleds.repository.dev.web;

import java.util.Date;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.dhasatra.multipleds.entity.web.InternetDownTime;

@Repository
public interface InternetDownTimeRepositoryDev extends JpaRepository<InternetDownTime, Date>
{
	
}