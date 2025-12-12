package edu.najah.cap.advance.assignments.assignment2.Handler;

import edu.najah.cap.advance.assignments.assignment2.Event.Event;

public class SecurityHandler implements EventHandler {
    @Override
    public void handle(Event event) {
        System.out.println("[SECURITY] Processing security event: " + event.getId());
        System.out.println("[SECURITY] Additional analysis for the event");
    }
}
