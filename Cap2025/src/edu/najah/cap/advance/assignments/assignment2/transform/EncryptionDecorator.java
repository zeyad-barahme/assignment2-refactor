package edu.najah.cap.advance.assignments.assignment2.transform;

import edu.najah.cap.advance.assignments.assignment2.Event;

public class EncryptionDecorator extends PayloadTransformerDecorator {

    public EncryptionDecorator(PayloadTransformer wrapped) {
        super(wrapped);
    }

    @Override
    public String transform(Event event) {
        String data = super.transform(event);

        if (event.isEncrypt()) {
            data = "ENC(" + data + ")";
        }
        return data;
    }
}
