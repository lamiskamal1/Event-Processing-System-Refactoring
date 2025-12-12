package edu.najah.cap.advance.assignments.assignment2;

import edu.najah.cap.advance.assignments.assignment2.Event.Event;
import edu.najah.cap.advance.assignments.assignment2.observers.Observer;

public class Logger implements Observer {
    @Override
    public void update(Event event) {
        System.out.println("[LOG] Processed event " + event.getId() + " type " + event.getType());
    }
}
