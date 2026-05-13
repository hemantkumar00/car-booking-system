package com.study.dtos;

public class CompleteBookingResponseDto {
    private Double amountToPay;
    private String message;
    private ResponseStatus status;

    @Override
    public String toString() {
        return "CompleteBookingResponseDto{" +
                "amountToPay=" + amountToPay +
                ", message='" + message + '\'' +
                ", status=" + status +
                '}';
    }

    public Double getAmountToPay() {
        return amountToPay;
    }

    public void setAmountToPay(Double amountToPay) {
        this.amountToPay = amountToPay;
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
