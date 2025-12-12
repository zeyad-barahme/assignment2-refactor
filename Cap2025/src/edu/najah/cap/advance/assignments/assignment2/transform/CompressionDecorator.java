package edu.najah.cap.advance.assignments.assignment2.transform;

import edu.najah.cap.advance.assignments.assignment2.Event;

public class CompressionDecorator extends PayloadTransformerDecorator {

    public CompressionDecorator(PayloadTransformer wrapped) {
        super(wrapped);
    }

    @Override
    public String transform(Event event) {
        String data = super.transform(event);

        if (event.isCompress()) {
            data = "CMP(" + data + ")";
        }
        return data;
    }
}
