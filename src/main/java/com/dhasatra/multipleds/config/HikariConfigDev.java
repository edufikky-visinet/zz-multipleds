package com.dhasatra.multipleds.config;

import java.util.Properties;

import com.zaxxer.hikari.HikariConfig;

public class HikariConfigDev extends HikariConfig
{
	protected final HikariPropertiesDev hikariPropertiesDev;

    //protected final String PERSISTENCE_UNIT_NAME = "write";

    protected final Properties JPA_PROPERTIES_DEV = new Properties()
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

    protected HikariConfigDev(HikariPropertiesDev hikariPropertiesDev)
    {
        this.hikariPropertiesDev = hikariPropertiesDev;
        setPoolName(this.hikariPropertiesDev.getPoolName());
        //setMinimumIdle(this.hikariPropertiesDev.getMinimumIdle());
        setMaximumPoolSize(this.hikariPropertiesDev.getMaximumPoolSize());
        //setIdleTimeout(this.hikariPropertiesDev.getIdleTimeout());
    }
    
}