package com.dhasatra.multipleds.test;

import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import com.zaxxer.hikari.HikariDataSource;
import com.zaxxer.hikari.HikariPoolMXBean;

import lombok.extern.log4j.Log4j2;

@Order(Ordered.HIGHEST_PRECEDENCE + 2)
@Log4j2
@Component
public class TestConnPoolProdDev implements CommandLineRunner
{	
	@Qualifier("dataSourceProd")
	@Autowired	
	private HikariDataSource dataSourceProd;
	
	@Qualifier("dataSourceDev")
	@Autowired	
	private HikariDataSource dataSourceDev;
	
	@Override
	public void run(String... args) throws Exception 
	{
		HikariPoolMXBean poolMXBeanProd = dataSourceProd.getHikariPoolMXBean();
		log.info("\n\nRun poolMXBean Prod: {}\n", new JSONObject()
				.put("name", poolMXBeanProd)
				.put("total", poolMXBeanProd.getTotalConnections())
				.put("active", poolMXBeanProd.getActiveConnections())
				.put("idle", poolMXBeanProd.getIdleConnections())
				.put("waiting", poolMXBeanProd.getThreadsAwaitingConnection())
				.toString()
		);
		
		HikariPoolMXBean poolMXBeanDev = dataSourceDev.getHikariPoolMXBean();
		log.info("\n\nRun poolMXBean Dev: {}\n", new JSONObject()
				.put("name", poolMXBeanDev)
				.put("total", poolMXBeanDev.getTotalConnections())
				.put("active", poolMXBeanDev.getActiveConnections())
				.put("idle", poolMXBeanDev.getIdleConnections())
				.put("waiting", poolMXBeanDev.getThreadsAwaitingConnection())
				.toString()
		);
	}

}