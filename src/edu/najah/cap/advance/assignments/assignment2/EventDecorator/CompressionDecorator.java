package edu.najah.cap.advance.assignments.assignment2.EventDecorator;

import edu.najah.cap.advance.assignments.assignment2.Event.Event;

public class CompressionDecorator extends EventDecorator {
    @Override
    public String decorate(String data, Event event) {
        if (event.isCompress()) {
            data = "(Compress" + data + ")";
            System.out.println("[CompressionDecorator] ");
        }
        return super.decorate(data, event);
    }
}
