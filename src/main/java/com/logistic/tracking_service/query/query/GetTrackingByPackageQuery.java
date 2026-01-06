package com.logistic.tracking_service.query.query;

public class GetTrackingByPackageQuery {

    private String packageId;

    public GetTrackingByPackageQuery(String packageId) {
        this.packageId = packageId;
    }

    public String getPackageId() {
        return packageId;
    }

    public void setPackageId(String packageId) {
        this.packageId = packageId;
    }
}