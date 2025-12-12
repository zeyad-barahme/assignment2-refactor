package edu.najah.cap.advance.assignments.assignment2.observer;

import edu.najah.cap.advance.assignments.assignment2.Dashboard;
import edu.najah.cap.advance.assignments.assignment2.Event;

public class DashboardObserver implements EventObserver {

    private final Dashboard dashboard;

    public DashboardObserver(Dashboard dashboard) {
        this.dashboard = dashboard;
    }

    @Override
    public void onEventProcessed(Event event) {
        dashboard.updateMetrics(event);
    }
}
