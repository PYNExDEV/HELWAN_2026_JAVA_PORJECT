package com.mycompany.mavenproject;
public class TicketRuleManager {
    private MetroDatabase db;
    private PermissionChecker auth;
    private double baseFare;
    private double perStationRate;

    public TicketRuleManager(MetroDatabase db, PermissionChecker auth, double baseFare, double perStationRate) {
        this.db = db;
        this.perStationRate=perStationRate;
        this.auth=auth;
        this.baseFare=baseFare; 
    }

    public double calculateFare(MetroLine line, Station origin, Station dest) {
        int stops = line.getStationCountBetween(origin, dest);
        if (stops < 0) {
            throw new IllegalArgumentException("Invalid origin or destination for this line.");
        }
        return baseFare + (stops * perStationRate);
    }
    
    public Ticket sellTicket(Trip trip, Station origin, Station dest) {
        auth.requireStaff();
        MetroLine line = trip.getLine();
        double fare = calculateFare(line, origin, dest);
        String ticketId = String.valueOf(db.getTickets().size() + 1);
        Ticket ticket = new Ticket(ticketId, origin, dest, trip, fare);
        db.getTickets().add(ticket);
        return ticket;
    }

    public void cancelTicket(String ticketId) {
        auth.requireStaff();
        for (int i = 0; i < db.getTickets().size(); i++) {
            Ticket ticket = db.getTickets().get(i);
            if (ticket.getTicketId().equals(ticketId)) {
                if (ticket.getStatus() == TicketStatus.ACTIVE) {
                    ticket.cancel(ticket.getFare());
                }
                return;
            }
        }
    }

    public void validateTicket(String ticketId) {
        auth.requireStaff();
        for (int i = 0; i < db.getTickets().size(); i++) {
            Ticket ticket = db.getTickets().get(i);
            if (ticket.getTicketId().equals(ticketId)) {
                ticket.markAsUsed();
                return;
            }
        }
    }
}
