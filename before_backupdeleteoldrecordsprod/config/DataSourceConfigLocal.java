package com.dhasatra.multipleds.config;

import javax.persistence.EntityManagerFactory;

import org.hibernate.jpa.HibernatePersistenceProvider;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.annotation.EnableTransactionManagement;

import com.zaxxer.hikari.HikariDataSource;

@Configuration
@ConfigurationProperties("spring.datasource-local")
@EnableTransactionManagement
@EnableJpaRepositories(
        entityManagerFactoryRef = "entityManagerFactoryLocal",
        transactionManagerRef = "transactionManagerLocal",
        basePackages = {"com.dhasatra.multipleds.repository.local"}
)
public class DataSourceConfigLocal extends HikariConfigLocal
{
	public DataSourceConfigLocal(HikariPropertiesLocal hikariPropertiesLocal) {
        super(hikariPropertiesLocal);
    }
	
	@Bean
    public HikariDataSource dataSourceLocal() {
        return new HikariDataSource(this);
    }
	
	@Bean
    public LocalContainerEntityManagerFactoryBean entityManagerFactoryLocal(final HikariDataSource dataSourceLocal)
	{
        return new LocalContainerEntityManagerFactoryBean() {{
            setDataSource(dataSourceLocal);
            setPersistenceProviderClass(HibernatePersistenceProvider.class);
            //setPersistenceUnitName("write");
            setPackagesToScan("com.dhasatra.multipleds.entity");
            setJpaProperties(JPA_PROPERTIES_LOCAL);
        }};
    }
	
	@Bean
    public PlatformTransactionManager transactionManagerLocal(EntityManagerFactory entityManagerFactoryLocal) {
        return new JpaTransactionManager(entityManagerFactoryLocal);
    }
	
}