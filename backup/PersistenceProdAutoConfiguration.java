package com.dhasatra.multipleds.repository.prod;

import java.util.HashMap;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.jdbc.DataSourceBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.PropertySource;
import org.springframework.core.env.Environment;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.orm.jpa.vendor.HibernateJpaVendorAdapter;
import org.springframework.transaction.PlatformTransactionManager;

import lombok.extern.log4j.Log4j2;

@Log4j2
@Configuration
@PropertySource({"classpath:application.yml"})
@EnableJpaRepositories(
		basePackages = "com.dhasatra.multipleds.prod",
		entityManagerFactoryRef = "prodEntityManager",
		transactionManagerRef = "prodTransactionManager")
public class PersistenceProdAutoConfiguration
{
	@Autowired
    private Environment env;
	
    @Bean
    @ConfigurationProperties(prefix="spring.datasource-prod")
    public DataSource prodDataSource() {
        return DataSourceBuilder.create().build();
    }
	
    @Primary
    @Bean
    public LocalContainerEntityManagerFactoryBean prodEntityManager() {
        final LocalContainerEntityManagerFactoryBean em = new LocalContainerEntityManagerFactoryBean();
        em.setDataSource(prodDataSource());
        em.setPackagesToScan("com.dhasatra.multipleds.prod");

        final HibernateJpaVendorAdapter vendorAdapter = new HibernateJpaVendorAdapter();
        em.setJpaVendorAdapter(vendorAdapter);
        final HashMap<String, Object> properties = new HashMap<String, Object>();
//        properties.put("hibernate.hbm2ddl.auto", env.getProperty("hibernate.hbm2ddl.auto"));
//        properties.put("hibernate.dialect", env.getProperty("hibernate.dialect"));
        em.setJpaPropertyMap(properties);
        
        log.info("\nShow sql prod: {}\n", env.getProperty("spring.jpa.show-sql"));

        return em;
    }

	@Primary
    @Bean
    public PlatformTransactionManager prodTransactionManager() {
        final JpaTransactionManager transactionManager = new JpaTransactionManager();
        transactionManager.setEntityManagerFactory(prodEntityManager().getObject());
        return transactionManager;
    }
	
}