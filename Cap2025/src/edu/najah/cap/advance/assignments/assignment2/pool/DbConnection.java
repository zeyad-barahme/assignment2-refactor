package edu.najah.cap.advance.assignments.assignment2.pool;

public class DbConnection {
    private final int id;

    public DbConnection(int id) {
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public void executeSave(String key, String value) {
        System.out.println("[Conn-" + id + "] executing save: " + key + ":" + value);
    }
}
