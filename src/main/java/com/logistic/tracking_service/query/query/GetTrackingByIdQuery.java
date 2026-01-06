package com.logistic.tracking_service.query.query;

public class GetTrackingByIdQuery {

    private String trackingId;

    public GetTrackingByIdQuery(String trackingId) {
        this.trackingId = trackingId;
    }

    public String getTrackingId() {
        return trackingId;
    }

    public void setTrackingId(String trackingId) {
        this.trackingId = trackingId;
    }
}