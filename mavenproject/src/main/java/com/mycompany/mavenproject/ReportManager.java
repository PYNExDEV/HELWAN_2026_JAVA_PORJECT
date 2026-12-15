package com.mycompany.mavenproject;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;



public class ReportManager {

    private MetroDatabase db;
    private PermissionChecker auth;


    public  ReportManager(MetroDatabase db, PermissionChecker auth) {
        this.db = db;
        this.auth=auth;
    }
    public  List<Trip> getTripReport(LocalDate date, MetroLine line, ServiceStatus status) {
    auth.requireAdmin();
    List<Trip> result = new ArrayList<>();
    for (Trip trip : db.getTrips()) {
        boolean dateOk = (date == null) || trip.getDepartureTime().toLocalDate().equals(date);
        boolean lineOk = (line == null) || (trip.getLine() == line);
        boolean statusOk = (status == null) || (trip.getServiceStatus() == status);

        if (dateOk && lineOk && statusOk) {
            result.add(trip);
        }
    }

    return result;
}
public Map<String, Integer> getTicketSalesByJourney() {
    auth.requireAdmin();
    Map<String, Integer> salesByJourney = new LinkedHashMap<>();
    for (Ticket ticket : db.getTickets()) {
        if (ticket.getStatus() == TicketStatus.CANCELLED) {continue;}
        String journey = ticket.getOriginStation().getName()
         + " -> " + ticket.getDestinationStation().getName();
        salesByJourney.put(journey, salesByJourney.getOrDefault(journey, 0) + 1);
    }

    return salesByJourney;
}

    public  double calculateRevenue(LocalDateTime start, LocalDateTime end){
        auth.requireAdmin();
        List<Double> revenue = new ArrayList<>();
        double totalRevenue=0.0;
        for (Ticket ticket : db.getTickets()) {
            boolean inTime = !ticket.getIssuedAt().isBefore(start) && !ticket.getIssuedAt().isAfter(end);

        if (inTime) {
            totalRevenue += ticket.getFare() - ticket.getRefundAmount();
        }
    }    
    return totalRevenue;
    }

} 