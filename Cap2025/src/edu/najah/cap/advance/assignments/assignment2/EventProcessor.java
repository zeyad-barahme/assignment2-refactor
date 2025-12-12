package edu.najah.cap.advance.assignments.assignment2;

import edu.najah.cap.advance.assignments.assignment2.handler.EventHandler;
import edu.najah.cap.advance.assignments.assignment2.handler.NoOpEventHandler;
import edu.najah.cap.advance.assignments.assignment2.handler.SecurityEventHandler;
import edu.najah.cap.advance.assignments.assignment2.handler.SystemEventHandler;
import edu.najah.cap.advance.assignments.assignment2.handler.UserEventHandler;
import edu.najah.cap.advance.assignments.assignment2.observer.DashboardObserver;
import edu.najah.cap.advance.assignments.assignment2.observer.EventPublisher;
import edu.najah.cap.advance.assignments.assignment2.observer.LoggerObserver;
import edu.najah.cap.advance.assignments.assignment2.template.AbstractEventProcessor;
import edu.najah.cap.advance.assignments.assignment2.transform.BasePayloadTransformer;
import edu.najah.cap.advance.assignments.assignment2.transform.CompressionDecorator;
import edu.najah.cap.advance.assignments.assignment2.transform.EncryptionDecorator;
import edu.najah.cap.advance.assignments.assignment2.transform.MetadataDecorator;
import edu.najah.cap.advance.assignments.assignment2.transform.PayloadTransformer;
import edu.najah.cap.advance.assignments.assignment2.proxy.ILogger;

import java.util.HashMap;
import java.util.Map;

public class EventProcessor extends AbstractEventProcessor {

    // Observer (Subject)
    private final EventPublisher publisher = new EventPublisher();

    // Strategy handlers: type -> handler
    private final Map<String, EventHandler> handlers = new HashMap<>();

    // Decorator chain
    private final PayloadTransformer transformer =
            new MetadataDecorator(
                    new CompressionDecorator(
                            new EncryptionDecorator(
                                    new BasePayloadTransformer()
                            )
                    )
            );

    public EventProcessor(Database database, Dashboard dashboard, ILogger logger)
    {
        super(database);

        // subscribe observers
        publisher.subscribe(new DashboardObserver(dashboard));
        publisher.subscribe(new LoggerObserver(logger));

        initHandlers();
    }

    private void initHandlers() {
        handlers.put("SECURITY", new SecurityEventHandler());
        handlers.put("USER", new UserEventHandler());
        handlers.put("SYSTEM", new SystemEventHandler());
    }

    @Override
    protected String transform(Event e) {
        return transformer.transform(e);
    }

    @Override
    protected void notifyObservers(Event e) {
        publisher.notifyObservers(e);
    }

    @Override
    protected void postHandle(Event e) {
        EventHandler handler = handlers.getOrDefault(e.getType(), new NoOpEventHandler());
        handler.handle(e);
    }
}
