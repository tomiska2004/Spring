package edu.bbte.idde.snim2308.ui;

import edu.bbte.idde.snim2308.dataacc.InMemoryEventDAO;
import edu.bbte.idde.snim2308.exception.EventNotFoundException;
import edu.bbte.idde.snim2308.service.EventService;
import edu.bbte.idde.snim2308.dataacc.model.CalendarModel;

import javax.swing.*;
import java.awt.*;
import java.sql.Date;
import java.time.LocalDateTime;

public class EventUI {
    private final EventService eventService;

    public EventUI() {
        InMemoryEventDAO eventDAO = new InMemoryEventDAO();
        this.eventService = new EventService(eventDAO);

        JFrame frame = new JFrame("Naptárkezelő rendszer");
        frame.setSize(1000, 800);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        JTextArea eventListTextArea = new JTextArea();
        eventListTextArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(eventListTextArea);
        frame.add(scrollPane, BorderLayout.CENTER);

        JPanel panel = new JPanel();
        JButton addButton = new JButton("Esemény hozzáadása");
        JButton listButton = new JButton("Események listázása");
        JButton searchButton = new JButton("Esemény keresése");
        JButton deleteButton = new JButton("Esemény törlése");
        JButton updateButton = new JButton("Esemény frissítése");

        panel.add(addButton);
        panel.add(listButton);
        panel.add(searchButton);
        panel.add(deleteButton);
        panel.add(updateButton);
        frame.add(panel, BorderLayout.SOUTH);

        addButton.addActionListener(e -> {
            String title = JOptionPane.showInputDialog("Esemény címe:");
            String location = JOptionPane.showInputDialog("Helyszín:");
            boolean isOnline = JOptionPane.showConfirmDialog(null, "Online esemény?", "Esemény típusa", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION;
            Integer maxParticipants = Integer.parseInt(JOptionPane.showInputDialog("Max résztvevők száma:"));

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

            int result = JOptionPane.showConfirmDialog(frame, dateTimePanel, "Válassz dátumot és időt", JOptionPane.OK_CANCEL_OPTION);
            if (result == JOptionPane.OK_OPTION) {
                int year = (int) yearBox.getSelectedItem();
                int month = (int) monthBox.getSelectedItem();
                int day = (int) dayBox.getSelectedItem();
                int hour = (int) hourSpinner.getValue();
                int minute = (int) minuteSpinner.getValue();

                try {
                    LocalDateTime dateTime = LocalDateTime.of(year, month, day, hour, minute);
                    CalendarModel Event=new CalendarModel(title, location, dateTime, isOnline, maxParticipants);
                    eventService.addEvent(Event);
                    JOptionPane.showMessageDialog(frame, "Esemény hozzáadva!");
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(frame, "Érvényes dátumot és időt kell kiválasztani.");
                }
            }
        });

        listButton.addActionListener(e -> {
            StringBuilder eventsList = new StringBuilder("Események:\n");
            eventService.getAllEvents().forEach(event -> eventsList.append(event.toString()).append("\n"));
            eventListTextArea.setText(eventsList.toString());
        });

        searchButton.addActionListener(e -> {
            String title = JOptionPane.showInputDialog("Add meg az esemény címét:");
            if (title != null && !title.trim().isEmpty()) {
                try {
                    CalendarModel event = eventService.getEventByTitle(title);
                    JOptionPane.showMessageDialog(null, "Esemény megtalálva: " + event);
                } catch (EventNotFoundException ex) {
                    JOptionPane.showMessageDialog(null, "Nem található esemény ezzel a címmel.");
                }
            } else {
                JOptionPane.showMessageDialog(null, "Az esemény címe nem lehet üres.");
            }
        });

        deleteButton.addActionListener(e -> {
            String idStr = JOptionPane.showInputDialog("Add meg a törlendő esemény ID-ját:");
            try {
                Long id = Long.parseLong(idStr);
                eventService.deleteEventById(id);
                JOptionPane.showMessageDialog(null, "Esemény törölve, ID: " + id);
                eventListTextArea.setText("");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(null, "Az ID egy számnak kell lennie.");
            } catch (EventNotFoundException ex) {
                JOptionPane.showMessageDialog(null, "Nem található esemény ezzel az ID-val.");
            }
        });

        updateButton.addActionListener(e -> {
            String idStr = JOptionPane.showInputDialog("Frissítendő esemény ID-je:");
            try {
                Long id = Long.parseLong(idStr);
                String newTitle = JOptionPane.showInputDialog("Új cím:");
                String newLocation = JOptionPane.showInputDialog("Új helyszín:");
                boolean isOnline = JOptionPane.showConfirmDialog(null, "Online esemény?", "Esemény típusa", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION;
                int maxParticipants = Integer.parseInt(JOptionPane.showInputDialog("Max résztvevők száma:"));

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

                int result = JOptionPane.showConfirmDialog(null, dateTimePanel, "Válassz új dátumot és időt", JOptionPane.OK_CANCEL_OPTION);
                if (result == JOptionPane.OK_OPTION) {
                    int year = (int) yearBox.getSelectedItem();
                    int month = (int) monthBox.getSelectedItem();
                    int day = (int) dayBox.getSelectedItem();
                    int hour = (int) hourSpinner.getValue();
                    int minute = (int) minuteSpinner.getValue();

                    LocalDateTime newDateTime = LocalDateTime.of(year, month, day, hour, minute);

                    CalendarModel updatedEvent = new CalendarModel(newTitle, newLocation, newDateTime, isOnline, maxParticipants);
                    updatedEvent.setId(id);
                    eventService.updateEvent(updatedEvent,id);
                    JOptionPane.showMessageDialog(null, "Esemény frissítve!");
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(null, "Az ID egy számnak kell lennie.");
            } catch (EventNotFoundException ex) {
                JOptionPane.showMessageDialog(null, "Nem található esemény ezzel az ID-val.");
            }
        });



        frame.setVisible(true);
    }


}

