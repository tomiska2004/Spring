package edu.bbte.idde.snim2308.dataacc.factory;

import edu.bbte.idde.snim2308.dataacc.EventDAO;

import java.util.Locale;

public abstract class DAOFactory {
    private static final class DAOFactoryHolder {
        private static final DAOFactory INSTANCE = createFactory();
    }

    public abstract EventDAO createEventDAO();

    public static DAOFactory getInstance() {
        return DAOFactoryHolder.INSTANCE;
    }

    private static DAOFactory createFactory() {
        String daoType = System.getenv("DAO_TYPE");
        if (daoType != null) {
            daoType = daoType.toLowerCase(Locale.ENGLISH);
            return switch (daoType) {
                case "jdbc" -> new JDBC4DAOFactory();
                case "inmemory" -> InMemoryDAOFactory.getInstance();
                default -> throw new IllegalArgumentException("Unsupported DAO type: " + daoType);
            };
        } else {
            throw new IllegalStateException("DAO_TYPE environment variable not set");
        }
    }
}
