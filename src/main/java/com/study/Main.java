package com.study;

import com.study.controllers.BookingController;
import com.study.controllers.SearchController;
import com.study.controllers.UserController;
import com.study.dtos.*;
import com.study.models.*;
import com.study.repositories.*;
import com.study.services.BookingService;
import com.study.services.SearchService;
import com.study.services.UserService;
import com.study.strategies.DayWisePriceStrategy;
import com.study.strategies.HourWisePriceStrategy;

import java.util.List;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        // Repositories (single instances)
        UserRepository userRepository = new UserRepository();
        LocationRepository locationRepository = new LocationRepository();
        StoreRepository storeRepository = new StoreRepository();
        VehicleRepository vehicleRepository = new VehicleRepository();
        RegisterRepository registerRepository = new RegisterRepository();
        InvoiceRepository invoiceRepository = new InvoiceRepository();

        // Services
        UserService userService = new UserService(userRepository);
        SearchService searchService = new SearchService(locationRepository);
        BookingService bookingService = new BookingService(vehicleRepository, userRepository, registerRepository, invoiceRepository);
        // Controllers
        UserController userController = new UserController(userService);
        SearchController searchController = new SearchController(searchService);
        BookingController bookingController = new BookingController(bookingService);

        // Seed demo data (locations, stores, vehicles)
        seed(locationRepository, storeRepository, vehicleRepository);

        // Start console UI loop
        runMenu(userController, searchController, bookingController);
    }
    private static void runMenu(
        UserController userController,
        SearchController searchController,
        BookingController bookingController
    ) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== Car Rental System ===");
            System.out.println("1. Create User");
            System.out.println("2. Search Cars by City");
            System.out.println("3. Book Vehicle");
            System.out.println("4. Complete Booking");
            System.out.println("0. Exit");
            System.out.print("Choose option: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> handleCreateUser(sc, userController);
                case 2 -> handleSearch(sc, searchController);
                case 3 -> handleBook(sc, bookingController);
                case 4 -> handleCompleteBooking(sc, bookingController);
                case 0 -> {
                    System.out.println("Exiting...");
                    return;
                }
                default -> System.out.println("Invalid option.");
            }
        }
    }private static void handleCreateUser(Scanner sc, UserController userController) {
        CreateUserRequestDto req = new CreateUserRequestDto();
        System.out.print("Enter email: ");
        req.setEmail(sc.nextLine());

        CreateUserResponseDto resp = userController.createUser(req);
        System.out.println(resp.getStatus() + " | userId=" + resp.getUserId());
    }
    private static void handleSearch(Scanner sc, SearchController searchController) {
        SearchRequestDto req = new SearchRequestDto();
        System.out.print("Enter city: ");
        req.setCityName(sc.nextLine());

        SearchResponseDto resp = searchController.searchCarByLocation(req);
        System.out.println("Status: " + resp.getResponseStatus());
        if (resp.getStores() != null) {
            resp.getStores().forEach(storeDto -> {
                System.out.println("Store: " + storeDto.getName());
                if (storeDto.getVehicles() != null) {
                    storeDto.getVehicles().forEach(v ->
                            System.out.println("  Vehicle: " + v.getRegistrationNo() + " " + v.getVehicleType()));
                }
            });
        }
    }
    private static void handleBook(Scanner sc, BookingController bookingController) {
        BookingRequestDto req = new BookingRequestDto();
        System.out.print("User Email: ");
        req.setUserId(sc.nextLine());
        System.out.print("Vehicle Id: ");
        req.setVehicleNo(sc.nextLine()              );
        System.out.print("Start time epoch(ms): ");
        req.setBookingDuration(sc.nextInt());// adjust enum/type in your DTO

        BookingResponseDto resp = bookingController.bookVehicle(req);
        System.out.println(resp);
    }
    private static void handleCompleteBooking(Scanner sc, BookingController bookingController) {
        CompleteBookingRequestDto req = new CompleteBookingRequestDto();
        System.out.print("Booking/Register Id: ");
        req.setBookingId(Long.parseLong(sc.nextLine()));
        System.out.println("Enter duration (in hours/days based on your pricing strategy): ");
        req.setDuration(sc.nextInt());
        sc.nextLine();

        CompleteBookingResponseDto resp = bookingController.completeBooking(req);
        System.out.println(resp);
    }

    private static void seed(
        LocationRepository locationRepository,
        StoreRepository storeRepository,
        VehicleRepository vehicleRepository
    ) {
        // Locations
        Location bangalore = new Location();
        bangalore.setCity("Bangalore");
        bangalore.setStatus(LocationStatus.OPERATING);

        Location hyderabad = new Location();
        hyderabad.setCity("Hyderabad");
        hyderabad.setStatus(LocationStatus.OPERATING);

        locationRepository.save(bangalore);
        locationRepository.save(hyderabad);

        // Stores
        Store blrStore1 = new Store();
        blrStore1.setName("BLR-MGROAD");
        blrStore1.setStatus(StoreStatus.OPEN);
        blrStore1.setLocation(bangalore);
        blrStore1.setPriceStrategy(new DayWisePriceStrategy());
        blrStore1.setPrePaidPercentage(20.0);

        Store blrStore2 = new Store();
        blrStore2.setName("BLR-WHITEFIELD");
        blrStore2.setStatus(StoreStatus.OPEN);
        blrStore2.setLocation(bangalore);
        blrStore2.setPriceStrategy(new DayWisePriceStrategy());
        blrStore2.setPrePaidPercentage(18.0);

        Store hydStore1 = new Store();
        hydStore1.setName("HYD-HITECH");
        hydStore1.setStatus(StoreStatus.OPEN);
        hydStore1.setLocation(hyderabad);
        hydStore1.setPriceStrategy(new HourWisePriceStrategy());
        hydStore1.setPrePaidPercentage(10.0);

        storeRepository.save(blrStore1);
        storeRepository.save(blrStore2);
        storeRepository.save(hydStore1);

        // Attach stores to locations
        bangalore.setStores(List.of(blrStore1, blrStore2));
        hyderabad.setStores(List.of(hydStore1));

        // Vehicles for BLR-MGROAD
        Vehicle v1 = new Vehicle();
        v1.setRegistrationNumber("KA01AB1234");
        v1.setVehicleType(VehicleType.CAR);
        v1.setVehicleStatus(VehicleStatus.AVAILABLE);
        v1.setStore(blrStore1);
        v1.setPrice(1000.0);

        Vehicle v2 = new Vehicle();
        v2.setRegistrationNumber("KA01CD5678");
        v2.setVehicleType(VehicleType.BIKE);
        v2.setVehicleStatus(VehicleStatus.AVAILABLE);
        v2.setStore(blrStore1);
        v2.setPrice(108.0);

        // Vehicles for BLR-WHITEFIELD
        Vehicle v3 = new Vehicle();
        v3.setRegistrationNumber("KA03EF1111");
        v3.setVehicleType(VehicleType.EV_BIKE);
        v3.setVehicleStatus(VehicleStatus.AVAILABLE);
        v3.setStore(blrStore2);
        v3.setPrice(100.0);

        // Vehicles for HYD-HITECH
        Vehicle v4 = new Vehicle();
        v4.setRegistrationNumber("TS09GH2222");
        v4.setVehicleType(VehicleType.EV_CAR);
        v4.setVehicleStatus(VehicleStatus.AVAILABLE);
        v4.setStore(hydStore1);
        v4.setPrice(104.0);

        vehicleRepository.save(v1);
        vehicleRepository.save(v2);
        vehicleRepository.save(v3);
        vehicleRepository.save(v4);

        // Attach vehicles to stores
        blrStore1.setVehicles(List.of(v1, v2));
        blrStore2.setVehicles(List.of(v3));
        hydStore1.setVehicles(List.of(v4));
    }
}
