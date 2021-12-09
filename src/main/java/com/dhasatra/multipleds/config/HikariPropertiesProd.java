package com.dhasatra.multipleds.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@Configuration
@PropertySource("classpath:application-${spring.profiles.active}.yml")
@ConfigurationProperties("spring.datasource-prod.hikari")
public class HikariPropertiesProd
{
	private String poolName;
    //private int minimumIdle;
    private int maximumPoolSize;
    //private int idleTimeout;
    
}