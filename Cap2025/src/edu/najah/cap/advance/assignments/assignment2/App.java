package edu.najah.cap.advance.assignments.assignment2;

import edu.najah.cap.advance.assignments.assignment2.pool.ConnectionPool;
import edu.najah.cap.advance.assignments.assignment2.proxy.LoggerProxy;
import edu.najah.cap.advance.assignments.assignment2.proxy.ILogger;

public class App {

    public static void main(String[] args) {


        ConnectionPool pool = new ConnectionPool(2);
        Database db = new Database(pool);


        ILogger loggerProxy = new LoggerProxy(true);


        EventProcessor eventProcessor =
                new EventProcessor(db, new Dashboard(), loggerProxy);


        Event e1 = new Event("USER", "user-click");
        e1.setEncrypt(true);
        e1.setAddMetadata(true);
        e1.setMetadata("u=42");
        eventProcessor.process(e1);


        Event e2 = new Event("SECURITY", "failed-login");
        e2.setCompress(true);
        eventProcessor.process(e2);
    }
}
