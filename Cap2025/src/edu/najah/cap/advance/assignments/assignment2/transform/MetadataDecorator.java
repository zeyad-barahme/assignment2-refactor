package edu.najah.cap.advance.assignments.assignment2.transform;

import edu.najah.cap.advance.assignments.assignment2.Event;

public class MetadataDecorator extends PayloadTransformerDecorator {

    public MetadataDecorator(PayloadTransformer wrapped) {
        super(wrapped);
    }

    @Override
    public String transform(Event event) {
        String data = super.transform(event);

        if (event.isAddMetadata()) {
            data = "META(" + event.getMetadata() + ")::" + data;
        }
        return data;
    }
}
