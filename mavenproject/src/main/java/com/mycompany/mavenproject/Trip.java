package com.mycompany.mavenproject;
import java.io.Serializable;
import java.time.LocalDateTime;

public class Trip implements Serializable {
    private final String tripId;
    private Train train;
    private MetroLine line;
    private LocalDateTime departureTime;
    private LocalDateTime arrivalTime;
    private ServiceStatus serviceStatus;

    public Trip(String tripId, Train train, MetroLine line, LocalDateTime departureTime, LocalDateTime arrivalTime) {
        this.tripId = tripId;
        this.train = train;
        this.line = line;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.serviceStatus = ServiceStatus.SCHEDULED;
    }

    public boolean overlapsWith(Trip other) {
        return this.departureTime.isBefore(other.arrivalTime)
                && other.departureTime.isBefore(this.arrivalTime);
    }

    public String getTripId() { return tripId; }
    public Train getTrain() { return train; }
    public MetroLine getLine() { return line; }
    public LocalDateTime getDepartureTime() { return departureTime; }
    public LocalDateTime getArrivalTime() { return arrivalTime; }
    public ServiceStatus getServiceStatus() { return serviceStatus; }

    public void setDepartureTime(LocalDateTime departureTime) { this.departureTime = departureTime; }
    public void setArrivalTime(LocalDateTime arrivalTime) { this.arrivalTime = arrivalTime; }
    public void setServiceStatus(ServiceStatus serviceStatus) { this.serviceStatus = serviceStatus; }
}
