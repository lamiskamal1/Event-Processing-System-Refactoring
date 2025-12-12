package edu.najah.cap.advance.assignments.assignment2.Handler;

import edu.najah.cap.advance.assignments.assignment2.Event.Event;
public class SystemHandler implements EventHandler {
    @Override
    public void handle(Event event) {
        System.out.println("[SYSTEM] Processing system event: " + event.getId());
        System.out.println("[SYSTEM] System audit logging");
    }
}
