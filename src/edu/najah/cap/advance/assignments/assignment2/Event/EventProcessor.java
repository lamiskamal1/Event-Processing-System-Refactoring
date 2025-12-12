package edu.najah.cap.advance.assignments.assignment2.Event;

import edu.najah.cap.advance.assignments.assignment2.Database.DatabaseProxy;
import edu.najah.cap.advance.assignments.assignment2.EventDecorator.CompressionDecorator;
import edu.najah.cap.advance.assignments.assignment2.EventDecorator.EncryptionDecorator;
import edu.najah.cap.advance.assignments.assignment2.EventDecorator.EventDecorator;
import edu.najah.cap.advance.assignments.assignment2.EventDecorator.MetadataDecorator;
import edu.najah.cap.advance.assignments.assignment2.Handler.*;
import edu.najah.cap.advance.assignments.assignment2.observers.Dashboard;
import edu.najah.cap.advance.assignments.assignment2.Logger;

import java.util.HashMap;
import java.util.Map;

public class EventProcessor {
    private EventNotifier notifier;
    private Map<String, EventHandler> handlers;
    private EventDecorator decoratorChain;
    private DatabaseProxy databaseProxy;

    public EventProcessor() {
        this.notifier = new EventNotifier();
        this.databaseProxy = new DatabaseProxy();
        setupHandlers();
        setupDecorators();
        setupObservers();
    }

    private void setupHandlers() {
        handlers = new HashMap<>();
        handlers.put("SECURITY", new SecurityHandler());
        handlers.put("USER", new UserHandler());
        handlers.put("SYSTEM", new SystemHandler());
    }

    private void setupDecorators() {
        EventDecorator encryption = new EncryptionDecorator();
        EventDecorator compression = new CompressionDecorator();
        EventDecorator metadata = new MetadataDecorator();

        encryption.setNext(compression);
        compression.setNext(metadata);

        decoratorChain = encryption;
    }

    private void setupObservers() {
        notifier.subscribe(new Dashboard());
        notifier.subscribe(new SecurityMonitor());
        notifier.subscribe(new Logger());
    }

    public void process(Event event) {
        System.out.println("\n=== Starting new event processing ===");

        // 1. Validation
        if (!isValid(event)) {
            System.out.println("Invalid event!");
            return;
        }

        event.setId(generateId(event));

        // 2. Notify observers
        notifier.notifyObservers(event);

        // 3. Apply decorators
        String processedData = decoratorChain.decorate(event.getPayload(), event);

        // 4. Handle by type
        EventHandler handler = handlers.get(event.getType());
        if (handler != null) {
            handler.handle(event);
        } else {
            System.out.println("[WARN] No handler for event type: " + event.getType());
        }

        // 5. Save to database
        databaseProxy.save(event.getId(), processedData);

        System.out.println("=== Event processing completed ===\n");
    }

    private boolean isValid(Event event) {
        return event.getPayload() != null && !event.getPayload().isEmpty();
    }

    private String generateId(Event event) {
        return "EVENT-" + System.currentTimeMillis() + "-" + Math.abs(event.hashCode());
    }
}