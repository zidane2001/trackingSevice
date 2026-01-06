package com.logistic.tracking_service.query.query;

public class GetAllTrackingsQuery {

    private String status;
    private String packageId;

    public GetAllTrackingsQuery() {
    }

    public GetAllTrackingsQuery(String status, String packageId) {
        this.status = status;
        this.packageId = packageId;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getPackageId() {
        return packageId;
    }

    public void setPackageId(String packageId) {
        this.packageId = packageId;
    }
}