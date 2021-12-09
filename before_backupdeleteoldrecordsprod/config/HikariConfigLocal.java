package com.dhasatra.multipleds.config;

import java.util.Properties;

import com.zaxxer.hikari.HikariConfig;

public class HikariConfigLocal extends HikariConfig
{
	protected final HikariPropertiesLocal hikariPropertiesLocal;

    //protected final String PERSISTENCE_UNIT_NAME = "write";

    protected final Properties JPA_PROPERTIES_LOCAL = new Properties()
    {
		private static final long serialVersionUID = -6406607432861799899L;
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

    protected HikariConfigLocal(HikariPropertiesLocal hikariPropertiesLocal)
    {
        this.hikariPropertiesLocal = hikariPropertiesLocal;
        setPoolName(this.hikariPropertiesLocal.getPoolName());
        setMinimumIdle(this.hikariPropertiesLocal.getMinimumIdle());
        setMaximumPoolSize(this.hikariPropertiesLocal.getMaximumPoolSize());
        setIdleTimeout(this.hikariPropertiesLocal.getIdleTimeout());
    }
    
}