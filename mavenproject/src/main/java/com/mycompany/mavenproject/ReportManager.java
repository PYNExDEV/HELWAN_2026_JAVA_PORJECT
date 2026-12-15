import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;


public class ReportManager {

    private MetroDatabase db;
    private PermissionChecker auth;


    public void ReportManager(MetroDatabase db, PermissionChecker auth) {
        this.db = db;
        this.auth=auth;
    }
    private List<Trip> getTripReport(LocalDate date, MetroLine line, ServiceStatus status) {
    if (!auth.isAdmin()) {
        throw new SecurityException("not admin");}
    List<Trip> result = new ArrayList<>();

    for (Trip trip : db.getTrips()) {
        boolean dateOk = (date == null) || trip.getDepartureTime().toLocalDate().equals(date);
        boolean lineOk = (line == null) || (trip.line == line);
        boolean statusOk = (status == null) || (trip.getServiceStatus() == status);

        if (dateOk && lineOk && statusOk) {
            result.add(trip);
        }
    }

    return result;
}
    private Map<Trip, Integer> getTicketSalesByJourney(){
        if (!auth.isAdmin()) {
        throw new SecurityException("not admin");}
    
    }

    private double calculateRevenue(LocalDateTime start, LocalDateTime end){
        if (!auth.isAdmin()) {
        throw new SecurityException("not admin");}
        List<Double> revenue = new ArrayList<>();
        for (Ticket ticket : db.getTickets()) {
            boolean isUsed =ticket.getStatus()==TicketStatus.USED;
            boolean inTime = !ticket.getIssuedAt().isBefore(start) && !ticket.getIssuedAt().isAfter(end);

        if (isUsed && inTime) {
            revenue.add(ticket.getFare());
        }
    }
    double totalRevenue = revenue.stream()
        .mapToDouble(Double::doubleValue)
        .sum();
    
    return totalRevenue;
    }

} 