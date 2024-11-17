package edu.bbte.idde.snim2308.config;

public class AppConfig {
    private String profile;
    private JdbcConfig jdbc;
    private InMemoryConfig inMemory;
    private String daoType;

    public String getDaoType() {
        return daoType;
    }

    public void setDaoType(String daoType) {
        this.daoType = daoType;
    }

    public JdbcConfig getJdbc() {
        return jdbc;
    }

    public String getProfile() {
        return profile;
    }

    public void setProfile(String profile) {
        this.profile = profile;
    }

    public InMemoryConfig getInMemory() {
        return inMemory;
    }

    public void setInMemory(InMemoryConfig inMemory) {
        this.inMemory = inMemory;
    }

    public void setJdbc(JdbcConfig jdbc) {
        this.jdbc = jdbc;
    }

    // Inner classes
    public static class JdbcConfig {
        private String jdbcUrl;
        private String driver;
        private String username;
        private String password;
        private int connectionPoolSize;

        public String getJdbcUrl() {
            return jdbcUrl;
        }

        public void setJdbcUrl(String jdbcUrl) {
            this.jdbcUrl = jdbcUrl;
        }

        public String getDriver() {
            return driver;
        }

        public void setDriver(String driver) {
            this.driver = driver;
        }

        public String getUsername() {
            return username;
        }

        public void setUsername(String username) {
            this.username = username;
        }

        public String getPassword() {
            return password;
        }

        public void setPassword(String password) {
            this.password = password;
        }

        public int getConnectionPoolSize() {
            return connectionPoolSize;
        }

        public void setConnectionPoolSize(int connectionPoolSize) {
            this.connectionPoolSize = connectionPoolSize;
        }
    }

    public static class InMemoryConfig {
        private int dataLimit;

        public int getDataLimit() {
            return dataLimit;
        }

        public void setDataLimit(int dataLimit) {
            this.dataLimit = dataLimit;
        }
    }
}
