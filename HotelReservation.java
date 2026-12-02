package CodeAlpha_HotelReservation;
import java.util.ArrayList;
import java.util.Scanner;

class Room {

    int roomNumber;
    String category;
    double price;
    boolean available;

    Room(int roomNumber, String category, double price) {
        this.roomNumber = roomNumber;
        this.category = category;
        this.price = price;
        this.available = true;
    }
}

class Booking {

    int bookingId;
    String customerName;
    Room room;
    int nights;
    double totalAmount;

    Booking(int bookingId, String customerName,
            Room room, int nights) {

        this.bookingId = bookingId;
        this.customerName = customerName;
        this.room = room;
        this.nights = nights;
        this.totalAmount = room.price * nights;
    }
}

public class HotelReservation {

    static Scanner sc = new Scanner(System.in);

    static ArrayList<Room> rooms = new ArrayList<>();
    static ArrayList<Booking> bookings = new ArrayList<>();

    static int nextBookingId = 1001;

    static void initializeRooms() {

        rooms.add(new Room(101, "Standard", 1500));
        rooms.add(new Room(102, "Standard", 1500));

        rooms.add(new Room(201, "Deluxe", 2500));
        rooms.add(new Room(202, "Deluxe", 2500));

        rooms.add(new Room(301, "Suite", 4000));
    }

    static void displayRooms() {

        System.out.println("\n--- AVAILABLE ROOMS ---");

        for (Room room : rooms) {

            if (room.available) {

                System.out.println(
                    "Room: " + room.roomNumber +
                    " | Category: " + room.category +
                    " | Price: Rs." + room.price
                );
            }
        }
    }

    static void bookRoom() {

        displayRooms();

        System.out.print("\nEnter room number: ");
        int number = sc.nextInt();
        sc.nextLine();

        Room selectedRoom = null;

        for (Room room : rooms) {

            if (room.roomNumber == number &&
                room.available) {

                selectedRoom = room;
                break;
            }
        }

        if (selectedRoom == null) {

            System.out.println("Room unavailable!");
            return;
        }

        System.out.print("Enter customer name: ");
        String name = sc.nextLine();

        System.out.print("Enter number of nights: ");
        int nights = sc.nextInt();
        sc.nextLine();

        if (nights <= 0) {
            System.out.println("Invalid number of nights!");
            return;
        }

        double amount = selectedRoom.price * nights;

        System.out.println("Total Amount: Rs." + amount);

        System.out.print("Confirm payment? (yes/no): ");
        String payment = sc.nextLine();

        if (payment.equalsIgnoreCase("yes")) {

            selectedRoom.available = false;

            Booking booking = new Booking(
                nextBookingId++,
                name,
                selectedRoom,
                nights
            );

            bookings.add(booking);

            System.out.println("Payment successful!");
            System.out.println("Booking successful!");
            System.out.println(
                "Booking ID: " + booking.bookingId
            );

        } else {

            System.out.println("Payment cancelled.");
        }
    }

    static void viewBookings() {

        if (bookings.isEmpty()) {

            System.out.println("No bookings found.");
            return;
        }

        System.out.println("\n--- BOOKING DETAILS ---");

        for (Booking b : bookings) {

            System.out.println(
                "Booking ID: " + b.bookingId +
                " | Customer: " + b.customerName +
                " | Room: " + b.room.roomNumber +
                " | Type: " + b.room.category +
                " | Nights: " + b.nights +
                " | Amount: Rs." + b.totalAmount
            );
        }
    }

    static void cancelBooking() {

        System.out.print("Enter booking ID to cancel: ");
        int id = sc.nextInt();
        sc.nextLine();

        Booking found = null;

        for (Booking b : bookings) {

            if (b.bookingId == id) {
                found = b;
                break;
            }
        }

        if (found != null) {

            found.room.available = true;
            bookings.remove(found);

            System.out.println("Booking cancelled successfully!");

        } else {

            System.out.println("Booking ID not found.");
        }
    }

    public static void main(String[] args) {

        initializeRooms();

        int choice;

        do {

            System.out.println("\n================================");
            System.out.println("    HOTEL RESERVATION SYSTEM");
            System.out.println("================================");

            System.out.println("1. View Available Rooms");
            System.out.println("2. Book a Room");
            System.out.println("3. View Booking Details");
            System.out.println("4. Cancel Booking");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    displayRooms();
                    break;

                case 2:
                    bookRoom();
                    break;

                case 3:
                    viewBookings();
                    break;

                case 4:
                    cancelBooking();
                    break;

                case 5:
                    System.out.println("Thank you for visiting!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 5);

        sc.close();
    }
}
