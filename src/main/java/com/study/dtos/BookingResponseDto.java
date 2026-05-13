package com.study.dtos;

public class BookingResponseDto {
    private Long bookingId;
    private Double bookingPrice;
    private int bookingDuration;
    private Double prePaidAmount;
    private String vehicleType;
    private String vehicleNo;
    private String message;
    private ResponseStatus status;

    @Override
    public String toString() {
        return "BookingResponseDto{" +
                "bookingId=" + bookingId +
                ", bookingPrice=" + bookingPrice +
                ", bookingDuration=" + bookingDuration +
                ", prePaidAmount=" + prePaidAmount +
                ", vehicleType='" + vehicleType + '\'' +
                ", vehicleNo='" + vehicleNo + '\'' +
                ", message='" + message + '\'' +
                ", status=" + status +
                '}';
    }

    public Long getBookingId() {
        return bookingId;
    }

    public void setBookingId(Long bookingId) {
        this.bookingId = bookingId;
    }

    public Double getBookingPrice() {
        return bookingPrice;
    }

    public void setBookingPrice(Double bookingPrice) {
        this.bookingPrice = bookingPrice;
    }

    public int getBookingDuration() {
        return bookingDuration;
    }

    public void setBookingDuration(int bookingDuration) {
        this.bookingDuration = bookingDuration;
    }

    public Double getPrePaidAmount() {
        return prePaidAmount;
    }

    public void setPrePaidAmount(Double prePaidAmount) {
        this.prePaidAmount = prePaidAmount;
    }

    public String getVehicleType() {
        return vehicleType;
    }

    public void setVehicleType(String vehicleType) {
        this.vehicleType = vehicleType;
    }

    public String getVehicleNo() {
        return vehicleNo;
    }

    public void setVehicleNo(String vehicleNo) {
        this.vehicleNo = vehicleNo;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public ResponseStatus getStatus() {
        return status;
    }

    public void setStatus(ResponseStatus status) {
        this.status = status;
    }
}
