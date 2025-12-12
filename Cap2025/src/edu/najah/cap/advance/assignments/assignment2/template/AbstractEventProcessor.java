package edu.najah.cap.advance.assignments.assignment2.template;

import edu.najah.cap.advance.assignments.assignment2.Database;
import edu.najah.cap.advance.assignments.assignment2.Event;

public abstract class AbstractEventProcessor {

    protected final Database database;

    protected AbstractEventProcessor(Database database) {
        this.database = database;
    }


    public final void process(Event event) {
        Event e = cloneEvent(event);

        if (!isValid(e)) {
            onInvalidEvent(e);
            return;
        }

        String data = transform(e);

        persist(e, data);

        notifyObservers(e);

        postHandle(e);
    }


    protected Event cloneEvent(Event event) {
        return event.clone(); // Prototype
    }

    protected boolean isValid(Event e) {
        return e.getPayload() != null && !e.getPayload().isEmpty();
    }

    protected void onInvalidEvent(Event e) {
        System.out.println("Invalid event");
    }

    protected abstract String transform(Event e);

    protected void persist(Event e, String data) {
        e.setId(System.currentTimeMillis() + "-" + Math.abs(data.hashCode()));
        database.save(e.getId(), data);
    }

    protected abstract void notifyObservers(Event e);

    protected abstract void postHandle(Event e);
}
