package edu.bbte.idde.snim2308;


import edu.bbte.idde.snim2308.dataacc.EventDAO;
import edu.bbte.idde.snim2308.dataacc.factory.DAOFactory;
import edu.bbte.idde.snim2308.service.EventService;
import edu.bbte.idde.snim2308.ui.EventUI;

public class Main {
    public static void main(String[] args) {
        DAOFactory daoFactory = DAOFactory.getInstance("jdbc");

        EventDAO eventDAO = daoFactory.createEventDAO();

        EventService eventService = new EventService(eventDAO);

        new EventUI(eventService);
    }
}
