package edu.najah.cap.advance.assignments.assignment2.Database;

public class DatabaseProxy {
    private DatabaseConnectionPool pool;

    public DatabaseProxy() {
        this.pool = DatabaseConnectionPool.getInstance();
    }

    public void save(String id, String data) {
        if (!hasPermission()) {
            System.out.println("[DatabaseProxy] No access permission!");
            return;
        }

        DatabaseConnectionPool.DatabaseConnection connection = pool.getConnection();
        if (connection == null) {
            System.out.println("[DatabaseProxy] No connections available!");
            return;
        }

        try {
            logOperation(id, data);
            connection.save(id, data);

        } finally {
            pool.releaseConnection(connection);
        }
    }

    private boolean hasPermission() {
        return true;
    }

    private void logOperation(String id, String data) {
        System.out.println("[DatabaseProxy] Logging operation: " + id);
    }
}
