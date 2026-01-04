package controller;

import model.Booking;
import service.ReservationService;
import java.util.Scanner;

public class MainController {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ReservationService service = new ReservationService();

        while (true) {
            System.out.println("\n--- BUS RESERVATION SYSTEM ---");
            System.out.println("1. Check Seat Availability");
            System.out.println("2. Book Ticket");
            System.out.println("3. Update Booking");
            System.out.println("4. Cancel Booking");
            System.out.println("5. Exit");

            int choice = sc.nextInt();

            try {
                switch (choice) {

                    case 1:
                        System.out.print("Enter Bus ID: ");
                        int busId = sc.nextInt();
                        System.out.println(service.checkAvailability(busId)
                                ? "Seats Available"
                                : "No Seats Available");
                        break;

                    case 2:
                        Booking booking = new Booking();
                        sc.nextLine();

                        System.out.print("Passenger Name: ");
                        booking.setPassengerName(sc.nextLine());

                        System.out.print("Source: ");
                        booking.setSource(sc.nextLine());

                        System.out.print("Destination: ");
                        booking.setDestination(sc.nextLine());

                        System.out.print("Bus Time: ");
                        booking.setBusTime(sc.nextLine());

                        System.out.print("Seat Number: ");
                        booking.setSeatNumber(sc.nextInt());

                        System.out.print("Bus ID: ");
                        booking.setBusId(sc.nextInt());

                        service.bookTicket(booking);
                        break;

                    case 3:
                        System.out.print("Booking ID: ");
                        int bookingId = sc.nextInt();
                        System.out.print("New Seat Number: ");
                        int newSeat = sc.nextInt();
                        service.updateBooking(bookingId, newSeat);
                        break;

                    case 4:
                        System.out.print("Booking ID: ");
                        int delId = sc.nextInt();
                        System.out.print("Bus ID: ");
                        int delBus = sc.nextInt();
                        service.cancelBooking(delId, delBus);
                        break;

                    case 5:
                        System.exit(0);
                }
            } catch (Exception e) {
                System.out.println("⚠ Error: " + e.getMessage());
            }
        }
    }
}
