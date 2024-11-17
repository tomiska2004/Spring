package edu.bbte.idde.snim2308.servlet;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import edu.bbte.idde.snim2308.dataacc.EventDAO;
import edu.bbte.idde.snim2308.dataacc.exception.DataAccessException;
import edu.bbte.idde.snim2308.dataacc.factory.DAOFactory;
import edu.bbte.idde.snim2308.dataacc.model.CalendarModel;
import edu.bbte.idde.snim2308.exception.EventNotFoundException;
import edu.bbte.idde.snim2308.service.EventService;
import edu.bbte.idde.snim2308.service.EventServiceInterface;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

@WebServlet("/events")
public class EventServlet extends HttpServlet {
    private EventServiceInterface eventService;
    private ObjectMapper objectMapper;
    private static final Logger logger = Logger.getLogger(EventServlet.class.getName());

    @Override
    public void init() {
        DAOFactory daoFactory = DAOFactory.getInstance();
        EventDAO eventDAO = daoFactory.createEventDAO();
        eventService = new EventService(eventDAO);
        objectMapper = new ObjectMapper();
        objectMapper.registerModule(new JavaTimeModule());
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String title = req.getParameter("title");
        resp.setContentType("application/json");

        try {
            if (title != null && !title.isBlank()) { // Use isBlank() to check for blank strings
                CalendarModel event = eventService.getEventByTitle(title);
                if (event != null) {
                    resp.getWriter().write(objectMapper.writeValueAsString(event));
                } else {
                    resp.setStatus(HttpServletResponse.SC_NOT_FOUND);
                    resp.getWriter().write("{\"error\":\"Event with title '" + title + "' not found\"}");
                }
            } else {
                List<CalendarModel> events = eventService.getAllEvents();
                resp.getWriter().write(objectMapper.writeValueAsString(events));
            }
        } catch (EventNotFoundException e) {
            resp.setStatus(HttpServletResponse.SC_NOT_FOUND);
            resp.getWriter().write("{\"error\":\"Event not found\"}");
        } catch (DataAccessException e) {
            logger.log(Level.SEVERE, "Data access error: ", e);
            resp.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            resp.getWriter().write("{\"error\":\"Internal server error\"}");
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            CalendarModel event = objectMapper.readValue(req.getInputStream(), CalendarModel.class);
            eventService.addEvent(event);
            resp.setStatus(HttpServletResponse.SC_CREATED);
            resp.getWriter().write(objectMapper.writeValueAsString(event));
        } catch (JsonProcessingException e) {
            logger.log(Level.SEVERE, "Failed to parse JSON: ", e);
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid JSON format");
        } catch (DataAccessException e) {
            logger.log(Level.SEVERE, "Data access error: ", e);
            resp.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Failed to access data");
        }
    }

    @Override
    protected void doDelete(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String idParam = req.getParameter("id").trim();

        if (idParam.isEmpty()) { // Handle missing ID parameter
            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            resp.getWriter().write("{\"error\":\"Event ID is required\"}");
            return;
        }

        try {
            Long id = Long.parseLong(idParam);
            eventService.deleteEventById(id);
            resp.setStatus(HttpServletResponse.SC_OK);
            resp.getWriter().write("{\"message\":\"Event deleted\"}");
        } catch (NumberFormatException e) {
            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            resp.getWriter().write("{\"error\":\"Invalid event ID\"}");
        } catch (EventNotFoundException e) {
            resp.setStatus(HttpServletResponse.SC_NOT_FOUND);
            resp.getWriter().write("{\"error\":\"Event not found\"}");
        }
    }

    @Override
    protected void doPut(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String idParam = req.getParameter("id").trim();
        if (idParam.isEmpty()) { // Handle missing ID parameter
            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            resp.getWriter().write("{\"error\":\"Event ID is required\"}");
            return;
        }

        try {
            Long id = Long.parseLong(idParam);
            CalendarModel updatedEvent = objectMapper.readValue(req.getReader(), CalendarModel.class);
            eventService.updateEvent(updatedEvent, id);
            resp.setStatus(HttpServletResponse.SC_OK);
            resp.getWriter().write(objectMapper.writeValueAsString(updatedEvent));
        } catch (NumberFormatException e) {
            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            resp.getWriter().write("{\"error\":\"Invalid event ID\"}");
        } catch (EventNotFoundException e) {
            resp.setStatus(HttpServletResponse.SC_NOT_FOUND);
            resp.getWriter().write("{\"error\":\"Event not found\"}");
        }
    }
}
