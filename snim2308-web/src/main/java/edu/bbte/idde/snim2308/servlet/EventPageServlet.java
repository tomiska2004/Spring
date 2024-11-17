package edu.bbte.idde.snim2308.servlet;

import edu.bbte.idde.snim2308.dataacc.EventDAO;
import edu.bbte.idde.snim2308.dataacc.exception.DataAccessException;
import edu.bbte.idde.snim2308.dataacc.factory.DAOFactory;
import edu.bbte.idde.snim2308.dataacc.model.CalendarModel;
import edu.bbte.idde.snim2308.service.EventService;
import edu.bbte.idde.snim2308.service.EventServiceInterface;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

@WebServlet("/events-page")
public class EventPageServlet extends HttpServlet {
    private EventServiceInterface eventService;

    @Override
    public void init() {
        EventDAO eventDAO = DAOFactory.getInstance().createEventDAO();
        eventService = new EventService(eventDAO);
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            List<CalendarModel> events = eventService.getAllEvents();
            req.setAttribute("events", events);
            req.getRequestDispatcher("/events.jsp").forward(req, resp);
        } catch (DataAccessException e) {
            resp.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            resp.getWriter().write("Failed to load events.");
        }
    }
}
