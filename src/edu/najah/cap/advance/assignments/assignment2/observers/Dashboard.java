package edu.najah.cap.advance.assignments.assignment2.observers;

import edu.najah.cap.advance.assignments.assignment2.Event.Event;

public class Dashboard implements Observer {
    @Override
    public void update(Event event) {
        System.out.println("[Dashboard] Updated metrics for event: " + event.getId());
    }
}
