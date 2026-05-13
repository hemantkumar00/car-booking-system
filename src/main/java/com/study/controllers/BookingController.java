package com.study.controllers;

import com.study.dtos.*;
import com.study.models.Invoice;
import com.study.models.Register;
import com.study.services.BookingService;

public class BookingController {

    private final BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    public BookingResponseDto bookVehicle(BookingRequestDto request){
        BookingResponseDto bookingResponseDto = new BookingResponseDto();
        try {
            Register register = bookingService.bookVehicle(request.getUserId(), request.getVehicleNo(), request.getBookingDuration());
            bookingResponseDto.setBookingId(register.getId());
            bookingResponseDto.setBookingPrice(register.getAstAmount());
            bookingResponseDto.setPrePaidAmount(register.getPrePaidMin());
            bookingResponseDto.setVehicleNo(register.getVehicle().getRegistrationNumber());
            bookingResponseDto.setBookingDuration(request.getBookingDuration());
            bookingResponseDto.setMessage("Vehicle booked successfully");
            bookingResponseDto.setStatus(ResponseStatus.SUCCESS);
        } catch (Exception e) {
            bookingResponseDto.setMessage(e.getMessage());
            bookingResponseDto.setStatus(ResponseStatus.FAILURE);
        }
        return bookingResponseDto;
    }

    public CompleteBookingResponseDto completeBooking(CompleteBookingRequestDto request) {
        CompleteBookingResponseDto completeBookingResponseDto = new CompleteBookingResponseDto();
        try {
            Invoice invoice = bookingService.generateInvoice(request.getBookingId(), request.getDuration());
            completeBookingResponseDto.setAmountToPay(invoice.getFinalAmount());
            completeBookingResponseDto.setMessage("Booking successfully completed");
            completeBookingResponseDto.setStatus(ResponseStatus.SUCCESS);
        } catch (Exception e){
            completeBookingResponseDto.setMessage(e.getMessage());
            completeBookingResponseDto.setStatus(ResponseStatus.FAILURE);
        }
        return completeBookingResponseDto;
    }
}
