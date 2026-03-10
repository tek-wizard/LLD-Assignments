package com.example.reports;

public class App {
    public static void main(String[] args) {
        User student = new User("Jasleen", "STUDENT");
        User faculty = new User("Prof. Noor", "FACULTY");
        User admin = new User("Kshitij", "ADMIN");

        // Use Proxy instead of direct File objects
        Report publicReport = new ReportProxy("R-101", "Orientation Plan", "PUBLIC");
        Report facultyReport = new ReportProxy("R-202", "Midterm Review", "FACULTY");
        Report adminReport = new ReportProxy("R-303", "Budget Audit", "ADMIN");

        ReportViewer viewer = new ReportViewer();

        System.out.println("=== CampusVault Demo ===");

        viewer.open(publicReport, student); // Success
        System.out.println();

        viewer.open(facultyReport, student); // Denied
        System.out.println();

        viewer.open(facultyReport, faculty); // Success
        System.out.println();

        viewer.open(adminReport, admin); // Success (First load from disk)
        System.out.println();

        viewer.open(adminReport, admin); // Success (Cached - no disk load)
    }
}