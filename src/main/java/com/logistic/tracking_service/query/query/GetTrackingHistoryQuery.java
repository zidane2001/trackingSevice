package com.logistic.tracking_service.query.query;

public class GetTrackingHistoryQuery {

    private String trackingId;

    public GetTrackingHistoryQuery(String trackingId) {
        this.trackingId = trackingId;
    }

    public String getTrackingId() {
        return trackingId;
    }

    public void setTrackingId(String trackingId) {
        this.trackingId = trackingId;
    }
}