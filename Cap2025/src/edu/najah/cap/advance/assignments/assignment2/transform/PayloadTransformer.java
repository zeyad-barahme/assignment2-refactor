package edu.najah.cap.advance.assignments.assignment2.transform;

import edu.najah.cap.advance.assignments.assignment2.Event;

public interface PayloadTransformer {
    String transform(Event event);
}
