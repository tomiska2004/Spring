
package edu.bbte.idde.snim2308.ui;

import edu.bbte.idde.snim2308.dataacc.exception.DataAccessException;
import edu.bbte.idde.snim2308.dataacc.model.CalendarModel;
import edu.bbte.idde.snim2308.exception.EventNotFoundException;
import edu.bbte.idde.snim2308.service.EventService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.swing.*;
import java.awt.*;
import java.time.DateTimeException;
import java.time.LocalDateTime;

public class EventUI {
    private final EventService eventService;
    private final JTextArea eventListTextArea;
    private final JFrame frame;
    private static final Logger logger = LoggerFactory.getLogger(EventUI.class);


    public EventUI(EventService eventService) {
        this.eventService = eventService;

        frame = new JFrame("Naptárkezelő rendszer");
        frame.setSize(1000, 800);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        eventListTextArea = new JTextArea();
        eventListTextArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(eventListTextArea);
        frame.add(scrollPane, BorderLayout.CENTER);

        JPanel panel = getjPanel();
        frame.add(panel, BorderLayout.SOUTH);

        frame.setVisible(true);
        logger.info("EventUI initialized");
    }

    private JPanel getjPanel() {
        final JPanel panel = new JPanel();
        JButton addButton = new JButton("Esemény hozzáadása");
        addButton.addActionListener(e -> addEventAction());
        JButton listButton = new JButton("Események listázása");
        listButton.addActionListener(e -> {
            try {
                listEventsAction();
            } catch (DataAccessException ex) {
                throw new UIException("Failed to list events", ex);
            }
        });
        JButton searchButton = new JButton("Esemény keresése");
        searchButton.addActionListener(e -> searchEventAction());
        JButton deleteButton = new JButton("Esemény törlése");
        deleteButton.addActionListener(e -> deleteEventAction());
        JButton updateButton = new JButton("Esemény frissítése");
        updateButton.addActionListener(e -> updateEventAction());

        panel.add(addButton);
        panel.add(listButton);
        panel.add(searchButton);
        panel.add(deleteButton);
        panel.add(updateButton);
        return panel;
    }

    private void addEventAction() {
        String title = JOptionPane.showInputDialog("Esemény címe:");
        String location = JOptionPane.showInputDialog("Helyszín:");
        boolean isOnline = JOptionPane.showConfirmDialog(null,
                "Online esemény?", "Esemény típusa", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION;
        int maxParticipants;

        try {
            maxParticipants = Integer.parseInt(JOptionPane.showInputDialog("Max résztvevők száma:"));
        } catch (NumberFormatException e) {
            logger.error("Invalid input for max participants", e);
            JOptionPane.showMessageDialog(frame, "A résztvevők számának egy érvényes számnak kell lennie.");
            return;
        }

        LocalDateTime dateTime = getDateTimeFromUser();
        if (dateTime != null) {
            CalendarModel event = new CalendarModel(title, location, dateTime, isOnline, maxParticipants);
            try {
                eventService.addEvent(event);
                logger.info("Event added: {}", event);
            } catch (IllegalArgumentException e) {
                JOptionPane.showMessageDialog(frame, "Hibás bemenet");
                logger.error("Error adding event", e);
            } catch (DataAccessException e) {
                throw new UIException("Failed to add event", e);
            } catch (EventNotFoundException e) {
                throw new RuntimeException(e);
            }

            JOptionPane.showMessageDialog(frame, "Esemény hozzáadva!");
        }
    }

    private void listEventsAction() throws DataAccessException {
        StringBuilder eventsList = new StringBuilder("Események:\n");
        eventService.getAllEvents().forEach(event -> {
            eventsList.append(event);
            eventsList.append('\n');
        });
        eventListTextArea.setText(eventsList.toString());
        logger.info("Listed all events");
    }

    private void searchEventAction() {
        String title = JOptionPane.showInputDialog("Add meg az esemény címét:");
        if (title != null && !title.isBlank()) {
            try {
                CalendarModel event = eventService.getEventByTitle(title);
                JOptionPane.showMessageDialog(null, "Esemény megtalálva: " + event);
                logger.info("Event found: {}", event);
            } catch (EventNotFoundException ex) {
                JOptionPane.showMessageDialog(null, "Nem található esemény ezzel a címmel.");
                logger.warn("Event not found with title: {}", title);
            } catch (DataAccessException e) {
                throw new UIException("Failed to search event by title", e);
            }
        } else {
            JOptionPane.showMessageDialog(null, "Az esemény címe nem lehet üres.");
            logger.warn("Search attempted with empty title");
        }
    }

    private void deleteEventAction() {
        String idStr = JOptionPane.showInputDialog("Add meg a törlendő esemény ID-ját:");
        try {
            Long id = Long.parseLong(idStr);
            eventService.deleteEventById(id);
            JOptionPane.showMessageDialog(null, "Esemény törölve, ID: " + id);
            eventListTextArea.setText("");
            logger.info("Event deleted, ID: {}", id);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(null, "Az ID egy számnak kell lennie.");
            logger.error("Invalid ID format", ex);
        } catch (EventNotFoundException ex) {
            JOptionPane.showMessageDialog(null, "Nem található esemény ezzel az ID-val.");
            logger.warn("Event not found for ID: {}", idStr);
        }
    }

    private void updateEventAction() {
        String idStr = JOptionPane.showInputDialog("Frissítendő esemény ID-je:");
        try {
            Long id = Long.parseLong(idStr);
            String newTitle = JOptionPane.showInputDialog("Új cím:");
            String newLocation = JOptionPane.showInputDialog("Új helyszín:");
            boolean isOnline = JOptionPane.showConfirmDialog(null,
                    "Online esemény?", "Esemény típusa", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION;
            int maxParticipants = Integer.parseInt(JOptionPane.showInputDialog("Max résztvevők száma:"));

            LocalDateTime newDateTime = getDateTimeFromUser();
            if (newDateTime != null) {
                CalendarModel updatedEvent = new CalendarModel(newTitle,
                        newLocation, newDateTime, isOnline, maxParticipants);
                updatedEvent.setId(id);
                eventService.updateEvent(updatedEvent, id);
                JOptionPane.showMessageDialog(null, "Esemény frissítve!");
                logger.info("Event updated, ID: {}", id);
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(null, "Az ID egy számnak kell lennie.");
            logger.error("Invalid ID format for update", ex);
        } catch (EventNotFoundException | IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(null, "Nem található esemény ezzel az ID-val.");
            logger.warn("Event not found for update, ID: {}", idStr);
        }
    }

    private LocalDateTime getDateTimeFromUser() {
        JComboBox<Integer> yearBox = new JComboBox<>();
        int currentYear = LocalDateTime.now().getYear();
        for (int i = currentYear; i <= currentYear + 10; i++) {
            yearBox.addItem(i);
        }

        JComboBox<Integer> monthBox = new JComboBox<>();
        for (int i = 1; i <= 12; i++) {
            monthBox.addItem(i);
        }

        JComboBox<Integer> dayBox = new JComboBox<>();
        for (int i = 1; i <= 31; i++) {
            dayBox.addItem(i);
        }

        JSpinner hourSpinner = new JSpinner(new SpinnerNumberModel(12, 0, 23, 1));
        JSpinner minuteSpinner = new JSpinner(new SpinnerNumberModel(0, 0, 59, 1));

        JPanel dateTimePanel = new JPanel();
        dateTimePanel.add(new JLabel("Év:"));
        dateTimePanel.add(yearBox);
        dateTimePanel.add(new JLabel("Hónap:"));
        dateTimePanel.add(monthBox);
        dateTimePanel.add(new JLabel("Nap:"));
        dateTimePanel.add(dayBox);
        dateTimePanel.add(new JLabel("Óra:"));
        dateTimePanel.add(hourSpinner);
        dateTimePanel.add(new JLabel("Perc:"));
        dateTimePanel.add(minuteSpinner);

        int result = JOptionPane.showConfirmDialog(frame, dateTimePanel,
                "Válassz dátumot és időt", JOptionPane.OK_CANCEL_OPTION);
        if (result == JOptionPane.OK_OPTION) {
            int year = (int) yearBox.getSelectedItem();
            int month = (int) monthBox.getSelectedItem();
            int day = (int) dayBox.getSelectedItem();
            int hour = (int) hourSpinner.getValue();
            int minute = (int) minuteSpinner.getValue();
            try {
                return LocalDateTime.of(year, month, day, hour, minute);
            } catch (DateTimeException e) {
                JOptionPane.showMessageDialog(frame, "Érvényes dátumot és időt kell kiválasztani.");
                logger.warn("Date and time not legit");
            }
        }
        return null;
    }
}
