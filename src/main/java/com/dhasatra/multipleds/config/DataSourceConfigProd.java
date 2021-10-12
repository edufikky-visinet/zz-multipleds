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
@ConfigurationProperties("spring.datasource-prod")
@EnableTransactionManagement
@EnableJpaRepositories(
        entityManagerFactoryRef = "entityManagerFactoryProd",
        transactionManagerRef = "transactionManagerProd",
        basePackages = {"com.dhasatra.multipleds.repository.prod"}
)
public class DataSourceConfigProd extends HikariConfigProd
{
	public DataSourceConfigProd(HikariPropertiesProd hikariPropertiesProd) {
        super(hikariPropertiesProd);
    }
	
	@Bean
    public HikariDataSource dataSourceProd() {
        return new HikariDataSource(this);
    }
	
	@Bean
    public LocalContainerEntityManagerFactoryBean entityManagerFactoryProd(final HikariDataSource dataSourceProd)
	{
        return new LocalContainerEntityManagerFactoryBean() {{
            setDataSource(dataSourceProd);
            setPersistenceProviderClass(HibernatePersistenceProvider.class);
            //setPersistenceUnitName("read");
            setPackagesToScan("com.dhasatra.multipleds.entity");
            setJpaProperties(JPA_PROPERTIES_PROD);
        }};
    }
	
	@Bean
    public PlatformTransactionManager transactionManagerProd(EntityManagerFactory entityManagerFactoryProd) {
        return new JpaTransactionManager(entityManagerFactoryProd);
    }
	
}