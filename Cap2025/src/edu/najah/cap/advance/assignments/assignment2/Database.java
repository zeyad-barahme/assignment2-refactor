package edu.najah.cap.advance.assignments.assignment2;

import edu.najah.cap.advance.assignments.assignment2.pool.ConnectionPool;
import edu.najah.cap.advance.assignments.assignment2.pool.DbConnection;

public class Database {

    private final ConnectionPool pool;

    public Database(ConnectionPool pool) {
        this.pool = pool;
    }

    public void save(String id, String data) {
        DbConnection conn = null;
        try {
            conn = pool.acquire();
            conn.executeSave(id, data);
            System.out.println("[DB] Saved " + id + ":" + data);
        } finally {
            pool.release(conn);
        }
    }
}
