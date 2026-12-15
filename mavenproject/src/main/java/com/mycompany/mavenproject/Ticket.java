package com.mycompany.mavenproject;
import java.time.LocalDateTime;
import java.io.Serializable;
public class Ticket implements Serializable {
    private final  String ticketId;
    private final Station originStation;
    private final Station destinationStation;
    private final Trip trip;
    private final double fare;
    private TicketStatus status;
    private double refundAmount;
    private final LocalDateTime issuedAt;
    
    public Ticket(String ticketId, Station originStation, Station destinationStation, Trip trip, double fare) {
        this.ticketId = ticketId;
        this.originStation = originStation;
        this.trip = trip;
        this.destinationStation = destinationStation;
        this.fare = fare;
        this.status = TicketStatus.ACTIVE;
        this.refundAmount = 0.0;
        this.issuedAt = LocalDateTime.now();
    }

    public void markAsUsed() {
        this.status = TicketStatus.USED;
    }
    public void cancel(double refund) {
        this.refundAmount = refund;
        this.status = TicketStatus.CANCELLED;
    }
    
    public String getTicketId() {return ticketId;}
    public Station getOriginStation() {return originStation;}
    public Station getDestinationStation() {return destinationStation;}
    public Trip getTrip() {return trip;}
    public double getFare() {return fare;}
    public TicketStatus getStatus() {return status;}
    public double getRefundAmount() { return refundAmount;}
    public LocalDateTime getIssuedAt() { return issuedAt;}
}
