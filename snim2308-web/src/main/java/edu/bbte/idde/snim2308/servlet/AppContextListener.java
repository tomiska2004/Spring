package edu.bbte.idde.snim2308.servlet;

import edu.bbte.idde.snim2308.service.EventService;
import edu.bbte.idde.snim2308.service.EventServiceInterface;

import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;

@WebListener
public class AppContextListener implements ServletContextListener {
    @Override
    public void contextInitialized(ServletContextEvent sce) {
        EventServiceInterface eventService = new EventService();
        sce.getServletContext().setAttribute("eventService", eventService);
    }

    @Override
    public void contextDestroyed(ServletContextEvent sce) {

    }
}
