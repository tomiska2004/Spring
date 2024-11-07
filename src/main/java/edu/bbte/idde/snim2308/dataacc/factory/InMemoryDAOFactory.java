package edu.bbte.idde.snim2308.dataacc.factory;

import edu.bbte.idde.snim2308.dataacc.EventDAO;
import edu.bbte.idde.snim2308.dataacc.InMemoryEventDAO;

public final class InMemoryDAOFactory extends DAOFactory {
    private static final InMemoryDAOFactory INSTANCE = new InMemoryDAOFactory();

    private InMemoryDAOFactory() {
        super();
    }

    public static InMemoryDAOFactory getInstance() {
        return INSTANCE;
    }

    @Override
    public EventDAO createEventDAO() {
        return new InMemoryEventDAO();
    }
}
