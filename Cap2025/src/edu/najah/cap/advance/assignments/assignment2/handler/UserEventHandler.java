package edu.najah.cap.advance.assignments.assignment2.handler;

import edu.najah.cap.advance.assignments.assignment2.Event;

public class UserEventHandler implements EventHandler {

    @Override
    public void handle(Event event) {
        System.out.println("[USER] user-specific step for " + event.getId());
    }
}
