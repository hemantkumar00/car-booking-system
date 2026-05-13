package com.study.services;

import com.study.models.*;
import com.study.repositories.InvoiceRepository;
import com.study.repositories.RegisterRepository;
import com.study.repositories.UserRepository;
import com.study.repositories.VehicleRepository;

import java.util.Date;

public class BookingService {

    private final VehicleRepository vehicleRepository;
    private final UserRepository userRepository;
    private final RegisterRepository registerRepository;
    private final InvoiceRepository invoiceRepository;
    public BookingService(VehicleRepository vehicleRepository, UserRepository userRepository,  RegisterRepository registerRepository, InvoiceRepository invoiceRepository) {
        this.vehicleRepository = vehicleRepository;
        this.userRepository = userRepository;
        this.registerRepository = registerRepository;
        this.invoiceRepository = invoiceRepository;
    }
    public Register bookVehicle(String email, String vehicleNo, int bookingDuration) {
        Vehicle vehicle = vehicleRepository.findByRegistrationNumber(vehicleNo).orElseThrow(() -> new RuntimeException("Vehicle not found"));
        if(vehicle.getVehicleStatus() != VehicleStatus.AVAILABLE) {
            throw new RuntimeException("Vehicle status is not AVAILABLE");
        }
        vehicle.setVehicleStatus(VehicleStatus.BOOKED);
        User user = userRepository.findByEmail(email).orElseThrow(() -> new RuntimeException("User not found"));
        Register register = new Register();
        register.setVehicle(vehicle);
        register.setUser(user);
        register.setStore(vehicle.getStore());
        register.setDuration(bookingDuration);
        register.setRegisterDate(new Date());
        register.setStatus(RegisterStatus.COMPLETED); // can be incomplete and be updated later after payment.
        Double amount = vehicle.getStore().getPriceStrategy().calculate(vehicle, bookingDuration);
        register.setAstAmount(amount);
        Double minPrePayment = amount * vehicle.getStore().getPrePaidPercentage()/100;
        register.setPrePaidMin(minPrePayment);
        return registerRepository.save(register);
    }

    public Invoice generateInvoice(Long bookingId, int duration) {
        Register register = registerRepository.findById(bookingId).orElseThrow(() -> new RuntimeException("Register not found"));
        Invoice invoice = new Invoice();
        register.getVehicle().setVehicleStatus(VehicleStatus.AVAILABLE);
        invoice.setRegister(register);
        invoice.setSubmitDate(new Date());
        invoice.setFinalAmount(calculateAmount(register, duration));
        invoice.setTotalAmount(register.getStore().getPriceStrategy().calculate(register.getVehicle(), duration));
        return invoiceRepository.save(invoice);
    }

    private Double calculateAmount(Register register, int duration) {
        return register.getStore().getPriceStrategy().calculate(register.getVehicle(), duration) - register.getPrePaidMin();
    }
}
