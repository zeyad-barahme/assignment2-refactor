package edu.najah.cap.advance.assignments.assignment2.transform;

import edu.najah.cap.advance.assignments.assignment2.Event;

public class BasePayloadTransformer implements PayloadTransformer {

    @Override
    public String transform(Event event) {
        return event.getPayload(); // الأساس: بس يرجع الـ payload
    }
}
