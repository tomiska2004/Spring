
package edu.bbte.idde.snim2308.ui;

import edu.bbte.idde.snim2308.service.EventService;
import edu.bbte.idde.snim2308.exception.EventNotFoundException;

import javax.swing.*;
import java.awt.*;

public class EventUI {
    private final EventService eventService;

    public EventUI() {
        this.eventService =  new EventService();



        JFrame frame = new JFrame("Naptárkezelő rendszer");
        frame.setSize(800, 600);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        JTextArea eventListTextArea = new JTextArea();
        eventListTextArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(eventListTextArea);
        frame.add(scrollPane, BorderLayout.CENTER);

        JPanel panel = new JPanel(new GridLayout(1, 4));
        JButton addButton = new JButton("Esemény hozzáadása");
        JButton listButton = new JButton("Események listázása");
        JButton searchButton = new JButton("Esemény keresése cím alapján");
        JButton deleteButton = new JButton("Esemény törlése cím alapján");  // Új törlési gomb
        panel.add(addButton);
        panel.add(listButton);
        panel.add(searchButton);
        panel.add(deleteButton);
        frame.add(panel, BorderLayout.SOUTH);

        addButton.addActionListener(e -> {
            String title = JOptionPane.showInputDialog("Esemény címe:");
            String location = JOptionPane.showInputDialog("Helyszín:");
            boolean isOnline = JOptionPane.showConfirmDialog(null, "Online esemény?", "Esemény típusa", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION;

            try {
                eventService.addEvent(title, location, isOnline);
                JOptionPane.showMessageDialog(null, "Esemény hozzáadva!");
            } catch (IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(null, "Hiba: " + ex.getMessage());
            }
        });

        listButton.addActionListener(e -> {
            StringBuilder sb = new StringBuilder();
            eventService.getAllEvents().forEach(event -> sb.append(event).append("\n"));
            eventListTextArea.setText(sb.toString());
        });

        searchButton.addActionListener(e -> {
            String title = JOptionPane.showInputDialog("Add meg az esemény címét:");
            if (title != null && !title.trim().isEmpty()) {
                try {
                    eventService.getEventByTitle(title).ifPresentOrElse(
                            event -> JOptionPane.showMessageDialog(null, "Esemény megtalálva: " + event),
                            () -> JOptionPane.showMessageDialog(null, "Nem található esemény ezzel a címmel.")
                    );
                } catch (EventNotFoundException ex) {
                    JOptionPane.showMessageDialog(null, "Hiba: " + ex.getMessage());
                }
            } else {
                JOptionPane.showMessageDialog(null, "Az esemény címe nem lehet üres.");
            }
        });

        deleteButton.addActionListener(e -> {
            String title = JOptionPane.showInputDialog("Add meg a törlendő esemény címét:");
            if (title != null && !title.trim().isEmpty()) {
                try {
                    eventService.deleteEventByTitle(title);
                    JOptionPane.showMessageDialog(null, "Esemény törölve: " + title);
                    eventListTextArea.setText("");
                } catch (EventNotFoundException ex) {
                    JOptionPane.showMessageDialog(null, "Nem található esemény ezzel a címmel: " + title);
                }
            } else {
                JOptionPane.showMessageDialog(null, "Az esemény címe nem lehet üres.");
            }
        });

        frame.setVisible(true);
    }
}
