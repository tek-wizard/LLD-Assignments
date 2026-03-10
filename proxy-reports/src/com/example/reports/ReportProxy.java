package com.example.reports;

public class ReportProxy implements Report {
    private final String reportId;
    private final String title;
    private final String classification;
    private final AccessControl accessControl = new AccessControl();
    private RealReport realReport; // Cached reference for lazy loading

    public ReportProxy(String reportId, String title, String classification) {
        this.reportId = reportId;
        this.title = title;
        this.classification = classification;
    }

    @Override
    public void display(User user) {
        // 1. Access Control Check
        if (!accessControl.canAccess(user, classification)) {
            System.out.println("ACCESS DENIED for user " + user.getName() 
                    + " (Role: " + user.getRole() + ") to " + classification + " report.");
            return;
        }

        // 2. Lazy Loading & Caching
        if (realReport == null) {
            realReport = new RealReport(reportId, title, classification);
        }

        // 3. Delegation
        realReport.display(user);
    }
}