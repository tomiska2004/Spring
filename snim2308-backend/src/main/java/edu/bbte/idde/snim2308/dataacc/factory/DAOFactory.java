package edu.bbte.idde.snim2308.dataacc.factory;

import java.util.concurrent.atomic.AtomicReference;
import edu.bbte.idde.snim2308.dataacc.EventDAO;
import edu.bbte.idde.snim2308.config.AppConfig;
import edu.bbte.idde.snim2308.config.ConfigLoader;
import java.util.Locale;

public abstract class DAOFactory {

    private static final AtomicReference<DAOFactory> instance = new AtomicReference<>();

    public abstract EventDAO createEventDAO();

    public static DAOFactory getInstance() {
        return instance.updateAndGet(existingInstance -> {
            if (existingInstance == null) {
                AppConfig config = ConfigLoader.loadConfig();
                String daoType = config.getDaoType().toLowerCase(Locale.ENGLISH);

                switch (daoType) {
                    case "jdbc":
                        return new JDBC4DAOFactory(config.getJdbc());
                    case "inmemory":
                        return InMemoryDAOFactory.getInstance();
                    default:
                        throw new IllegalArgumentException("Unsupported DAO type: " + daoType);
                }
            }
            return existingInstance;
        });
    }
}