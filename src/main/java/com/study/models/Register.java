package com.study.models;

import java.util.Date;
import java.util.List;

public class Register extends BaseModel {
    private User user;
    private Vehicle vehicle;
    private Store store;
    private Double prePaidMin;
    private Double astAmount;
    private RegisterStatus status;
    private Date registerDate;
    private int duration;
    private List<Payment> payments;

    public List<Payment> getPayments() {
        return payments;
    }

    public void setPayments(List<Payment> payments) {
        this.payments = payments;
    }

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public void setVehicle(Vehicle vehicle) {
        this.vehicle = vehicle;
    }

    public Store getStore() {
        return store;
    }

    public void setStore(Store store) {
        this.store = store;
    }

    public Double getPrePaidMin() {
        return prePaidMin;
    }

    public void setPrePaidMin(Double prePaidMin) {
        this.prePaidMin = prePaidMin;
    }

    public Double getAstAmount() {
        return astAmount;
    }

    public void setAstAmount(Double astAmount) {
        this.astAmount = astAmount;
    }

    public RegisterStatus getStatus() {
        return status;
    }

    public void setStatus(RegisterStatus status) {
        this.status = status;
    }

    public Date getRegisterDate() {
        return registerDate;
    }

    public void setRegisterDate(Date registerDate) {
        this.registerDate = registerDate;
    }
}
