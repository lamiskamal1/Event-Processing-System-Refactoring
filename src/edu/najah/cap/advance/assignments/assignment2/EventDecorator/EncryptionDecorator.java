package edu.najah.cap.advance.assignments.assignment2.EventDecorator;

import edu.najah.cap.advance.assignments.assignment2.Event.Event;

public class EncryptionDecorator extends EventDecorator {
    @Override
    public String decorate(String data, Event event) {
        if (event.isEncrypt()) {
            data = "(Encryption" + data + ")";
            System.out.println("[EncryptionDecorator]");
        }
        return super.decorate(data, event);
    }
}
