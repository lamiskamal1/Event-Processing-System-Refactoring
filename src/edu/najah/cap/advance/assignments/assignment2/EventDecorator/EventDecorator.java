package edu.najah.cap.advance.assignments.assignment2.EventDecorator;

import edu.najah.cap.advance.assignments.assignment2.Event.Event;

public abstract class EventDecorator {
    protected EventDecorator nextDecorator;

    public void setNext(EventDecorator nextDecorator) {
        this.nextDecorator = nextDecorator;
    }

    public String decorate(String data, Event event) {
        if (nextDecorator != null) {
            return nextDecorator.decorate(data, event);
        }
        return data;
    }
}