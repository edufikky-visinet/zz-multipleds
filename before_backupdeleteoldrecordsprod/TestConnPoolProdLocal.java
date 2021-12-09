package com.dhasatra.multipleds;

import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.zaxxer.hikari.HikariDataSource;
import com.zaxxer.hikari.HikariPoolMXBean;

import lombok.extern.log4j.Log4j2;

@Log4j2
//@Component
public class TestConnPoolProdLocal implements CommandLineRunner
{	
	@Qualifier("dataSourceProd")
	@Autowired	
	private HikariDataSource dataSourceProd;
	
	@Qualifier("dataSourceLocal")
	@Autowired	
	private HikariDataSource dataSourceLocal;
	
	@Override
	public void run(String... args) throws Exception 
	{
		
		HikariPoolMXBean poolMXBeanProd = dataSourceProd.getHikariPoolMXBean();
		log.info("\nRun poolMXBean Prod:\n {}\n", new JSONObject()
				.put("name", poolMXBeanProd)
				.put("total", poolMXBeanProd.getTotalConnections())
				.put("active", poolMXBeanProd.getActiveConnections())
				.put("idle", poolMXBeanProd.getIdleConnections())
				.put("waiting", poolMXBeanProd.getThreadsAwaitingConnection())
				.toString()
		);
		
		HikariPoolMXBean poolMXBeanLocal = dataSourceLocal.getHikariPoolMXBean();
		log.info("\nRun poolMXBean Local:\n {}\n", new JSONObject()
				.put("name", poolMXBeanLocal)
				.put("total", poolMXBeanLocal.getTotalConnections())
				.put("active", poolMXBeanLocal.getActiveConnections())
				.put("idle", poolMXBeanLocal.getIdleConnections())
				.put("waiting", poolMXBeanLocal.getThreadsAwaitingConnection())
				.toString()
		);
	}

}