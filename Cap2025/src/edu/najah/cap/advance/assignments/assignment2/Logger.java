package edu.najah.cap.advance.assignments.assignment2;

import edu.najah.cap.advance.assignments.assignment2.proxy.ILogger;

public class Logger implements ILogger {

    @Override
    public void log(Event event) {
        System.out.println("[LOG] Processed event " + event.getId() + " type " + event.getType());
    }
}
