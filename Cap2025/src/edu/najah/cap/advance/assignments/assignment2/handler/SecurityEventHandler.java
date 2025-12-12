package edu.najah.cap.advance.assignments.assignment2.handler;

import edu.najah.cap.advance.assignments.assignment2.Event;

public class SecurityEventHandler implements EventHandler {

    @Override
    public void handle(Event event) {
        System.out.println("[SECURITY] extra analysis for " + event.getId());
        System.out.println("[SecurityMonitor] alert for " + event.getId());
    }
}
