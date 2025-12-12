package edu.najah.cap.advance.assignments.assignment2.Database;

import java.util.ArrayList;
import java.util.List;

public class DatabaseConnectionPool {
    private static DatabaseConnectionPool instance;
    private List<DatabaseConnection> availableConnections = new ArrayList<>();
    private List<DatabaseConnection> usedConnections = new ArrayList<>();
    private final int MAX_CONNECTIONS = 5;

    private DatabaseConnectionPool() {
        for (int i = 0; i < MAX_CONNECTIONS; i++) {
            availableConnections.add(new DatabaseConnection("Connection-" + i));
        }
    }

    public static synchronized DatabaseConnectionPool getInstance() {
        if (instance == null) {
            instance = new DatabaseConnectionPool();
        }
        return instance;
    }

    public synchronized DatabaseConnection getConnection() {
        if (availableConnections.isEmpty()) {
            System.out.println("[ConnectionPool]");
            return null;
        }

        DatabaseConnection connection = availableConnections.remove(0);
        usedConnections.add(connection);
        System.out.println("[ConnectionPool] " + connection.getId());
        return connection;
    }

    public synchronized void releaseConnection(DatabaseConnection connection) {
        usedConnections.remove(connection);
        availableConnections.add(connection);
        System.out.println("[ConnectionPool]  " + connection.getId());
    }

    public static class DatabaseConnection {
        private String id;

        public DatabaseConnection(String id) {
            this.id = id;
        }

        public String getId() { return id; }

        public void save(String id, String data) {
            System.out.println("[DB Connection " + this.id + "] save: " + id + " -> " + data);
        }
    }
}
