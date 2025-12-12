package edu.najah.cap.advance.assignments.assignment2.proxy;

import edu.najah.cap.advance.assignments.assignment2.Event;

public class LoggerProxy implements ILogger {

    private ILogger realLogger;
    private final boolean enableLogging;

    public LoggerProxy(boolean enableLogging) {
        this.enableLogging = enableLogging;
    }

    @Override
    public void log(Event event) {

        if (!enableLogging) {
            System.out.println("[LOG-PROXY] logging disabled, skipping...");
            return;
        }

        if (realLogger == null) {
            // Lazy initialization
            realLogger = new edu.najah.cap.advance.assignments.assignment2.Logger();
        }

        realLogger.log(event);
    }
}
