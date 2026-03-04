package com.zee.support;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class Main {

    private static final TicketRepo repo = new TicketRepo();

    public static void main(String[] args) {
        System.out.println("=== Support Ticket System ===");
        DB.testConnection();

        try (Scanner sc = new Scanner(System.in)) {
            while (true) {
                System.out.println();
                System.out.println("1) Create ticket");
                System.out.println("2) List tickets");
                System.out.println("3) View ticket by ID");
                System.out.println("4) Update status");
                System.out.println("5) Close ticket");
                System.out.println("0) Exit");
                System.out.print("Choose: ");

                String choice = sc.nextLine().trim();

                switch (choice) {
                    case "1" -> createTicket(sc);
                    case "2" -> listTickets();
                    case "3" -> viewTicket(sc);
                    case "4" -> updateStatus(sc);
                    case "5" -> closeTicket(sc);
                    case "0" -> {
                        System.out.println("Bye");
                        return;
                    }
                    default -> System.out.println("Invalid choice.");
                }
            }
        }
    }

    private static void createTicket(Scanner sc) {
        try {
            System.out.print("Client name: ");
            String name = sc.nextLine().trim();

            System.out.print("Email (optional): ");
            String email = sc.nextLine().trim();
            if (email.isEmpty()) email = null;

            System.out.print("Category: ");
            String category = sc.nextLine().trim();

            System.out.print("Priority: ");
            String priority = sc.nextLine().trim();

            System.out.print("Summary: ");
            String summary = sc.nextLine().trim();

            System.out.print("Details: ");
            String details = sc.nextLine().trim();

            Ticket t = new Ticket(name, email, category, priority, Status.OPEN, summary, details);
            long id = repo.create(t);

            System.out.println("Created ticket with ID: " + id);
        } catch (SQLException e) {
            System.out.println("Create failed:");
            System.out.println(e.getMessage());
        }
    }

    private static void listTickets() {
        try {
            List<Ticket> tickets = repo.listAll();
            if (tickets.isEmpty()) {
                System.out.println("No tickets found.");
                return;
            }
            for (Ticket t : tickets) {
                System.out.println(t.getId() + " | " + t.getStatus() + " | " + t.getPriority() + " | " + t.getClientName() + " | " + t.getSummary());
            }
        } catch (SQLException e) {
            System.out.println("List failed:");
            System.out.println(e.getMessage());
        }
    }

    private static void viewTicket(Scanner sc) {
        try {
            System.out.print("Ticket ID: ");
            long id = Long.parseLong(sc.nextLine().trim());

            Ticket t = repo.findById(id);
            if (t == null) {
                System.out.println("Not found.");
                return;
            }
            System.out.println(t);
        } catch (NumberFormatException e) {
            System.out.println("Invalid ID.");
        } catch (SQLException e) {
            System.out.println("View failed:");
            System.out.println(e.getMessage());
        }
    }

   private static void updateStatus(Scanner sc) {
    try {
        System.out.print("Ticket ID: ");
        long id = Long.parseLong(sc.nextLine().trim());

        System.out.print("New status (OPEN/IN_PROGRESS/CLOSED): ");
        String raw = sc.nextLine().trim().toUpperCase();

        Status newStatus = Status.valueOf(raw);

        boolean ok = repo.updateStatus(id, newStatus);
        if (ok) System.out.println("Updated.");
        else System.out.println("Not found.");

    } catch (NumberFormatException e) {
        System.out.println("Invalid ID.");
    } catch (IllegalArgumentException e) {
        System.out.println("Invalid status. Use OPEN, IN_PROGRESS, or CLOSED.");
    } catch (SQLException e) {
        System.out.println("Update failed:");
        System.out.println(e.getMessage());
    }
}

    private static void closeTicket(Scanner sc) {
        try {
            System.out.print("Ticket ID: ");
            long id = Long.parseLong(sc.nextLine().trim());

            boolean ok = repo.closeTicket(id);
            if (ok) System.out.println("Closed.");
            else System.out.println("Not found.");

        } catch (NumberFormatException e) {
            System.out.println("Invalid ID.");
        } catch (SQLException e) {
            System.out.println("Close failed:");
            System.out.println(e.getMessage());
        }
    }
}