package com.example.dialer;

import java.util.Date;

public class CallRecord {
    private String phoneNumber;
    private boolean isSuccess;
    private Date callDate;
    private long duration;

    public CallRecord(String phoneNumber, boolean isSuccess, Date callDate, long duration) {
        this.phoneNumber = phoneNumber;
        this.isSuccess = isSuccess;
        this.callDate = callDate;
        this.duration = duration;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public boolean isSuccess() {
        return isSuccess;
    }

    public void setSuccess(boolean success) {
        isSuccess = success;
    }

    public Date getCallDate() {
        return callDate;
    }

    public void setCallDate(Date callDate) {
        this.callDate = callDate;
    }

    public long getDuration() {
        return duration;
    }

    public void setDuration(long duration) {
        this.duration = duration;
    }
}
