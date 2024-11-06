package edu.bbte.idde.snim2308.dataacc.factory;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import edu.bbte.idde.snim2308.dataacc.EventDAO;
import edu.bbte.idde.snim2308.dataacc.jdbc.EventDAOImpl;

import javax.sql.DataSource;

public class JDBC4DAOFactory extends DAOFactory {
    private static final DataSource dataSource;

    static {
        HikariConfig config = new HikariConfig();
        config.setJdbcUrl("jdbc:sqlserver://localhost:1433;databaseName=EventManagement;trustServerCertificate=true;");
        config.setUsername("SA");
        config.setPassword("PingP@ng12");
        config.setMaximumPoolSize(10);
        dataSource = new HikariDataSource(config);
    }

    @Override
    public EventDAO createEventDAO() {
        return new EventDAOImpl(dataSource);
    }
}
