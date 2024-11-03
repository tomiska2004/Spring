package edu.bbte.idde.snim2308.dataacc.factory;

import edu.bbte.idde.snim2308.dataacc.EventDAO;
import edu.bbte.idde.snim2308.dataacc.InMemoryEventDAO;

public class InMemoryDAOFactory extends DAOFactory {
    @Override
    public EventDAO createEventDAO() {
        return new InMemoryEventDAO();
    }
}
