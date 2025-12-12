package edu.najah.cap.advance.assignments.assignment2.handler;

import edu.najah.cap.advance.assignments.assignment2.Event;

public class SystemEventHandler implements EventHandler {

    @Override
    public void handle(Event event) {
        System.out.println("[SYSTEM] system audit log " + event.getId());
    }
}
