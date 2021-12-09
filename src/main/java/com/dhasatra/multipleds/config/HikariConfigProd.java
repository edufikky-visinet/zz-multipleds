package com.dhasatra.multipleds.config;

import java.util.Properties;

import com.zaxxer.hikari.HikariConfig;

public class HikariConfigProd extends HikariConfig
{
	protected final HikariPropertiesProd hikariPropertiesProd;

    //protected final String PERSISTENCE_UNIT_NAME = "read";

    protected final Properties JPA_PROPERTIES_PROD = new Properties()
    {
		private static final long serialVersionUID = 1L;
		{
	        //put("hibernate.dialect", "org.hibernate.dialect.PostgreSQLDialect");
	        //put("hibernate.hbm2ddl.auto", "update");
	        //put("hibernate.hbm2ddl.auto", "none");
	        //put("hibernate.ddl-auto", "update");
	        put("hibernate.ddl-auto", "none");
	        put("show-sql", "false");
	        put("database", "postgresql");
	        put("database-platform", "org.hibernate.dialect.PostgreSQLDialect");
	        put("open-in-view", "false");
	        put("generate-ddl", "false");
	        put("properties.hibernate.jdbc.lob.non_contextual_creation", "true");
    	}
    };

    protected HikariConfigProd(HikariPropertiesProd hikariPropertiesProd)
    {
        this.hikariPropertiesProd = hikariPropertiesProd;
        setPoolName(this.hikariPropertiesProd.getPoolName());
        //setMinimumIdle(this.hikariPropertiesProd.getMinimumIdle());
        setMaximumPoolSize(this.hikariPropertiesProd.getMaximumPoolSize());
        //setIdleTimeout(this.hikariPropertiesProd.getIdleTimeout());
    }
    
}