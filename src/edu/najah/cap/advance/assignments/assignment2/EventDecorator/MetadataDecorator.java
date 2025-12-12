package edu.najah.cap.advance.assignments.assignment2.EventDecorator;

import edu.najah.cap.advance.assignments.assignment2.Event.Event;


public class MetadataDecorator extends EventDecorator {
    @Override
    public String decorate(String data, Event event) {
        if (event.isAddMetadata() && event.getMetadata() != null) {
            data = "(Metadata" + event.getMetadata() + ")::" + data;
            System.out.println("[MetadataDecorator]");
        }
        return super.decorate(data, event);
    }
}
