package edu.najah.cap.advance.assignments.assignment2.Handler;

import edu.najah.cap.advance.assignments.assignment2.Event.Event;

public class UserHandler implements EventHandler {
    @Override
    public void handle(Event event) {
        System.out.println("[USER] Processing user event: " + event.getId());
        System.out.println("[USER] User-specific step");
    }
}
