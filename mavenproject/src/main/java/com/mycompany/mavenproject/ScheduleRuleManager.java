package com.mycompany.mavenproject;

import java.time.LocalDateTime;

public class ScheduleRuleManager {
    private final MetroDatabase db;
    private final PermissionChecker auth;
    private int counter = 1;

    public ScheduleRuleManager(MetroDatabase db, PermissionChecker auth) {
        this.db = db;
        this.auth = auth;
    }

    public boolean hasConflict(Train train, LocalDateTime dep, LocalDateTime arr, String ignoreTripId) {
        for (Trip t : db.getTrips()) {
            if (ignoreTripId != null && t.getTripId().equals(ignoreTripId)) continue;
            if (t.getServiceStatus() == ServiceStatus.CANCELLED) continue;

            boolean sameTrain = t.getTrain().getTrainId().equals(train.getTrainId());
            boolean timeOverlap = t.getDepartureTime().isBefore(arr) && dep.isBefore(t.getArrivalTime());

            if (sameTrain && timeOverlap) return true;
        }
        return false;
    }

    public Trip createTrip(Train train, MetroLine line, LocalDateTime dep, LocalDateTime arr) {
        if (!auth.isAdmin()) throw new SecurityException("Admin only");
        if (!dep.isBefore(arr)) throw new IllegalArgumentException("Invalid times");
        if (hasConflict(train, dep, arr, null)) throw new IllegalStateException("Train conflict");

        Trip trip = new Trip("TRP-" + counter++, train, line, dep, arr);
        db.getTrips().add(trip);
        train.setServiceStatus(ServiceStatus.SCHEDULED);
        return trip;
    }

    public void updateTrip(String tripId, LocalDateTime dep, LocalDateTime arr) {
        if (!auth.isAdmin()) throw new SecurityException("Admin only");
        if (!dep.isBefore(arr)) throw new IllegalArgumentException("Invalid times");

        Trip trip = findTrip(tripId);
        if (hasConflict(trip.getTrain(), dep, arr, tripId)) {
            throw new IllegalStateException("Train conflict");
        }
        trip.setDepartureTime(dep);
        trip.setArrivalTime(arr);
    }

    public void updateTripStatus(String tripId, ServiceStatus status) {
        if (!auth.isAdmin()) throw new SecurityException("Admin only");

        Trip trip = findTrip(tripId);
        trip.setServiceStatus(status);
        trip.getTrain().setServiceStatus(status);
    }

    private Trip findTrip(String tripId) {
        for (Trip t : db.getTrips()) {
            if (t.getTripId().equals(tripId)) return t;
        }
        throw new IllegalArgumentException("Trip not found");
    }
}

