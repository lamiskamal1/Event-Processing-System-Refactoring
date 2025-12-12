package edu.najah.cap.advance.assignments.assignment2;

import edu.najah.cap.advance.assignments.assignment2.Event.Event;
import edu.najah.cap.advance.assignments.assignment2.Event.EventProcessor;

public class App {
    public static void main(String[] args) {

        EventProcessor processor = new EventProcessor();

        Event userEvent = new Event("USER", "User Click");
        userEvent.setEncrypt(true);
        userEvent.setAddMetadata(true);
        userEvent.setMetadata("User=123");
        System.out.println(" Processing User Event:");
        processor.process(userEvent);
        Event securityEvent = new Event("SECURITY", "Failed Login");
        securityEvent.setCompress(true);

        System.out.println(" Processing Security Event:");
        processor.process(securityEvent);

        Event systemEvent = new Event("SYSTEM", "System Startup");

        System.out.println(" Processing System Event:");
        processor.process(systemEvent);

        System.out.println(" Cloning Event (Prototype):");
        Event clonedEvent = userEvent.clone();
        clonedEvent.setPayload("Modified User Click");
        processor.process(clonedEvent);
    }
}
