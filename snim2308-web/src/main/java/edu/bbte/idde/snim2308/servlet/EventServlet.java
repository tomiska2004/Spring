package edu.bbte.idde.snim2308.servlet;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import edu.bbte.idde.snim2308.dataacc.exception.DataAccessException;
import edu.bbte.idde.snim2308.dataacc.model.CalendarModel;
import edu.bbte.idde.snim2308.exception.EventNotFoundException;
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
        // Fetch shared EventService instance from the ServletContext
        eventService = (EventServiceInterface) getServletContext().getAttribute("eventService");
        objectMapper = new ObjectMapper();
        objectMapper.registerModule(new JavaTimeModule());
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String idParam = req.getParameter("id");
        resp.setContentType("application/json");

        try {
            if (idParam != null && !idParam.isBlank()) {
                Long id = Long.parseLong(idParam);

                CalendarModel event = eventService.getEventById(id)
                        .orElseThrow(() -> new EventNotFoundException("Event not found"));

                objectMapper.writeValue(resp.getWriter(), event);
            } else {
                List<CalendarModel> events = eventService.getAllEvents();
                objectMapper.writeValue(resp.getWriter(), events);
            }
        } catch (NumberFormatException e) {
            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            objectMapper.writeValue(resp.getWriter(), new ErrorMessage("Invalid event ID"));
        } catch (EventNotFoundException e) {
            resp.setStatus(HttpServletResponse.SC_NOT_FOUND);
            objectMapper.writeValue(resp.getWriter(), new ErrorMessage(e.getMessage()));
        } catch (DataAccessException e) {
            logger.log(Level.SEVERE, "Data access error: ", e);
            resp.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            objectMapper.writeValue(resp.getWriter(), new ErrorMessage("Internal server error"));
        }
    }


    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("application/json");

        try {
            CalendarModel event = objectMapper.readValue(req.getInputStream(), CalendarModel.class);
            eventService.addEvent(event);
            resp.setStatus(HttpServletResponse.SC_CREATED);
            objectMapper.writeValue(resp.getWriter(), event);
        } catch (JsonProcessingException e) {
            logger.log(Level.WARNING, "Failed to parse JSON: ", e);
            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            objectMapper.writeValue(resp.getWriter(), new ErrorMessage("Invalid JSON format"));
        } catch (DataAccessException | EventNotFoundException e) {
            logger.log(Level.SEVERE, "Data access error: ", e);
            resp.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            objectMapper.writeValue(resp.getWriter(), new ErrorMessage("Failed to access data"));
        }
    }

    @Override
    protected void doDelete(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("application/json");
        String idParam = req.getParameter("id");

        try {
            if (idParam != null && idParam.isBlank()) {
                resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
                objectMapper.writeValue(resp.getWriter(), new ErrorMessage("Event ID is required"));
                return;
            }

            Long id = Long.parseLong(idParam);
            eventService.deleteEventById(id);
            objectMapper.writeValue(resp.getWriter(), new ErrorMessage("Event deleted"));
        } catch (NumberFormatException e) {
            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            objectMapper.writeValue(resp.getWriter(), new ErrorMessage("Invalid event ID"));
        } catch (IllegalArgumentException e) {
            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            objectMapper.writeValue(resp.getWriter(), new ErrorMessage(e.getMessage()));
        } catch (EventNotFoundException e) {
            resp.setStatus(HttpServletResponse.SC_NOT_FOUND);
            objectMapper.writeValue(resp.getWriter(), new ErrorMessage("Event not found"));
        }
    }

    @Override
    protected void doPut(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("application/json");
        String idParam = req.getParameter("id");

        try {
            if (idParam != null && idParam.isBlank()) {
                resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
                objectMapper.writeValue(resp.getWriter(), new ErrorMessage("Event ID is required"));
                return;
            }


            Long id = Long.parseLong(idParam);
            CalendarModel updatedEvent = objectMapper.readValue(req.getReader(), CalendarModel.class);
            eventService.updateEvent(updatedEvent, id);
            objectMapper.writeValue(resp.getWriter(), updatedEvent);
        } catch (NumberFormatException e) {
            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            objectMapper.writeValue(resp.getWriter(), new ErrorMessage("Invalid event ID"));
        } catch (IllegalArgumentException e) {
            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            objectMapper.writeValue(resp.getWriter(), new ErrorMessage(e.getMessage()));
        } catch (EventNotFoundException e) {
            resp.setStatus(HttpServletResponse.SC_NOT_FOUND);
            objectMapper.writeValue(resp.getWriter(), new ErrorMessage("Event not found"));
        } catch (JsonProcessingException e) {
            logger.log(Level.WARNING, "Failed to parse JSON: ", e);
            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            objectMapper.writeValue(resp.getWriter(), new ErrorMessage("Invalid JSON format"));
        } catch (IllegalStateException e) {
            logger.log(Level.SEVERE, "Failed to parse JSON: ", e);
            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            objectMapper.writeValue(resp.getWriter(), new ErrorMessage("Invalid input"));
        }
    }
}
