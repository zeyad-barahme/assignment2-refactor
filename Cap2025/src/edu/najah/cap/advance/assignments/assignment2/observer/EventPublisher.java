package edu.najah.cap.advance.assignments.assignment2.observer;

import edu.najah.cap.advance.assignments.assignment2.Event;

import java.util.ArrayList;
import java.util.List;

public class EventPublisher {

    private final List<EventObserver> observers = new ArrayList<>();

    public void subscribe(EventObserver observer) {
        observers.add(observer);
    }

    public void unsubscribe(EventObserver observer) {
        observers.remove(observer);
    }

    public void notifyObservers(Event event) {
        for (EventObserver o : observers) {
            o.onEventProcessed(event);
        }
    }
}
