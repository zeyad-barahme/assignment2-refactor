package edu.najah.cap.advance.assignments.assignment2.transform;

import edu.najah.cap.advance.assignments.assignment2.Event;

public abstract class PayloadTransformerDecorator implements PayloadTransformer {

    protected final PayloadTransformer wrapped;

    protected PayloadTransformerDecorator(PayloadTransformer wrapped) {
        this.wrapped = wrapped;
    }

    @Override
    public String transform(Event event) {
        return wrapped.transform(event);
    }
}
