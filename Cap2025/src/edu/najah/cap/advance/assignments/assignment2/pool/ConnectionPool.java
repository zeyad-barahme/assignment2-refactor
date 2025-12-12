package edu.najah.cap.advance.assignments.assignment2.pool;

import java.util.ArrayDeque;
import java.util.Deque;

public class ConnectionPool {

    private final Deque<DbConnection> available = new ArrayDeque<>();
    private final int maxSize;
    private int created = 0;

    public ConnectionPool(int maxSize) {
        this.maxSize = maxSize;
    }

    public synchronized DbConnection acquire() {
        if (!available.isEmpty()) {
            return available.pop();
        }
        if (created < maxSize) {
            created++;
            return new DbConnection(created);
        }
        throw new RuntimeException("No available connections in pool (max=" + maxSize + ")");
    }

    public synchronized void release(DbConnection connection) {
        if (connection != null) {
            available.push(connection);
        }
    }
}
