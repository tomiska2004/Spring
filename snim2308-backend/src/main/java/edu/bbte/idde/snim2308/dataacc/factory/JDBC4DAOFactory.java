package edu.bbte.idde.snim2308.dataacc.factory;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import edu.bbte.idde.snim2308.dataacc.EventDAO;
import edu.bbte.idde.snim2308.dataacc.jdbc.EventDAOImpl;
import edu.bbte.idde.snim2308.config.AppConfig;

import javax.sql.DataSource;

public class JDBC4DAOFactory extends DAOFactory {

    private final DataSource dataSource;

    // Constructor accepting JdbcConfig
    public JDBC4DAOFactory(AppConfig.JdbcConfig jdbcConfig) {
        super();
        HikariConfig hikariConfig = new HikariConfig();
        hikariConfig.setJdbcUrl(jdbcConfig.getJdbcUrl());
        hikariConfig.setUsername(jdbcConfig.getUsername());
        hikariConfig.setPassword(jdbcConfig.getPassword());
        hikariConfig.setMaximumPoolSize(jdbcConfig.getConnectionPoolSize());
        hikariConfig.setDriverClassName(jdbcConfig.getDriver());

        dataSource = new HikariDataSource(hikariConfig);
    }

    @Override
    public EventDAO createEventDAO() {
        return new EventDAOImpl(dataSource);
    }
}
