package com.example.travelpartnerfinder.models;

import java.io.Serializable;

public class Trip implements Serializable {
    private String tripId;
    private String userId;
    private String fromLocation;
    private String destination;
    private long startDate;
    private long endDate;
    private String transport;
    private int groupSize;
    private String description;

    public Trip() {}

    public Trip(String tripId, String userId, String fromLocation, String destination, long startDate, long endDate, String transport, int groupSize, String description) {
        this.tripId = tripId;
        this.userId = userId;
        this.fromLocation = fromLocation;
        this.destination = destination;
        this.startDate = startDate;
        this.endDate = endDate;
        this.transport = transport;
        this.groupSize = groupSize;
        this.description = description;
    }

    public String getTripId() { return tripId; }
    public void setTripId(String tripId) { this.tripId = tripId; }

    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }

    public String getFromLocation() { return fromLocation; }
    public void setFromLocation(String fromLocation) { this.fromLocation = fromLocation; }

    public String getDestination() { return destination; }
    public void setDestination(String destination) { this.destination = destination; }

    public long getStartDate() { return startDate; }
    public void setStartDate(long startDate) { this.startDate = startDate; }

    public long getEndDate() { return endDate; }
    public void setEndDate(long endDate) { this.endDate = endDate; }

    public String getTransport() { return transport; }
    public void setTransport(String transport) { this.transport = transport; }

    public int getGroupSize() { return groupSize; }
    public void setGroupSize(int groupSize) { this.groupSize = groupSize; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}
