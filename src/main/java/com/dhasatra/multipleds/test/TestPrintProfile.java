package com.dhasatra.multipleds.test;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import lombok.extern.log4j.Log4j2;

@Order(Ordered.HIGHEST_PRECEDENCE + 1)
@Component
@Log4j2
public class TestPrintProfile implements CommandLineRunner
{
	@Value("${spring.profiles.active}")
	private String activeProfile;
	
	@Override
	public void run(String... args) throws Exception 
	{
		log.info("\n\nActive Profile: {}\n", activeProfile);
	}

}