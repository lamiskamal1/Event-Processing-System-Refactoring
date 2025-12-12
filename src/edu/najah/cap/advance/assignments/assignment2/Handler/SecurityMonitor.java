package edu.najah.cap.advance.assignments.assignment2.Handler;

import edu.najah.cap.advance.assignments.assignment2.Event.Event;
import edu.najah.cap.advance.assignments.assignment2.observers.Observer;

public class SecurityMonitor implements Observer {
    @Override
    public void update(Event event) {
        if ("SECURITY".equals(event.getType())) {
            System.out.println("[SecurityMonitor] Security alert for event: " + event.getId());
        }
    }
}
