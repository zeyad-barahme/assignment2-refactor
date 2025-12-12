package edu.najah.cap.advance.assignments.assignment2.observer;

import edu.najah.cap.advance.assignments.assignment2.Event;
import edu.najah.cap.advance.assignments.assignment2.proxy.ILogger;

public class LoggerObserver implements EventObserver {

    private final ILogger logger;

    public LoggerObserver(ILogger logger) {
        this.logger = logger;
    }

    @Override
    public void onEventProcessed(Event event) {
        logger.log(event);
    }
}
