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
@ConfigurationProperties("spring.datasource-dev")
@EnableTransactionManagement
@EnableJpaRepositories(
        entityManagerFactoryRef = "entityManagerFactoryDev",
        transactionManagerRef = "transactionManagerDev",
        basePackages = {"com.dhasatra.multipleds.repository.dev"}
)
public class DataSourceConfigDev extends HikariConfigDev
{
	public DataSourceConfigDev(HikariPropertiesDev hikariPropertiesDev) {
        super(hikariPropertiesDev);
    }
	
	@Bean
    public HikariDataSource dataSourceDev() {
        return new HikariDataSource(this);
    }
	
	@Bean
    public LocalContainerEntityManagerFactoryBean entityManagerFactoryDev(final HikariDataSource dataSourceDev)
	{
        return new LocalContainerEntityManagerFactoryBean() {{
            setDataSource(dataSourceDev);
            setPersistenceProviderClass(HibernatePersistenceProvider.class);
            //setPersistenceUnitName("write");
            setPackagesToScan("com.dhasatra.multipleds.entity");
            setJpaProperties(JPA_PROPERTIES_DEV);
        }};
    }
	
	@Bean
    public PlatformTransactionManager transactionManagerDev(EntityManagerFactory entityManagerFactoryDev) {
        return new JpaTransactionManager(entityManagerFactoryDev);
    }
	
}