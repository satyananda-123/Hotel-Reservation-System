import java.util.*;
import java.io.*;

// Room class
class Room {
    int roomNumber;
    String category;
    double price;
    boolean isBooked;

    Room(int roomNumber, String category, double price) {
        this.roomNumber = roomNumber;
        this.category = category;
        this.price = price;
        this.isBooked = false;
    }
}

// Booking class
class Booking {
    String customerName;
    int roomNumber;
    String category;
    double amountPaid;

    Booking(String customerName, int roomNumber, String category, double amountPaid) {
        this.customerName = customerName;
        this.roomNumber = roomNumber;
        this.category = category;
        this.amountPaid = amountPaid;
    }
}

// Hotel class
class Hotel {
    ArrayList<Room> rooms = new ArrayList<>();
    ArrayList<Booking> bookings = new ArrayList<>();

    Hotel() {
        rooms.add(new Room(101, "Standard", 2000));
        rooms.add(new Room(102, "Standard", 2000));
        rooms.add(new Room(201, "Deluxe", 3500));
        rooms.add(new Room(202, "Deluxe", 3500));
        rooms.add(new Room(301, "Suite", 6000));
    }

    void showAvailableRooms() {
        System.out.println("\n--- Available Rooms ---");
        for (Room r : rooms) {
            if (!r.isBooked) {
                System.out.println("Room " + r.roomNumber + " | "
                        + r.category + " | ₹" + r.price);
            }
        }
    }

    void bookRoom(Scanner sc) {
        showAvailableRooms();
        System.out.print("Enter room number to book: ");
        int roomNo = sc.nextInt();
        sc.nextLine();

        for (Room r : rooms) {
            if (r.roomNumber == roomNo && !r.isBooked) {
                System.out.print("Enter customer name: ");
                String name = sc.nextLine();

                System.out.println("Amount to pay: ₹" + r.price);
                System.out.print("Confirm payment (yes/no): ");
                String confirm = sc.nextLine();

                if (confirm.equalsIgnoreCase("yes")) {
                    r.isBooked = true;
                    bookings.add(new Booking(name, r.roomNumber, r.category, r.price));
                    saveBookingToFile(name, r.roomNumber, r.category, r.price);
                    System.out.println("Room booked successfully!");
                } else {
                    System.out.println("Payment cancelled.");
                }
                return;
            }
        }
        System.out.println("Invalid room number or room already booked.");
    }

    void cancelBooking(Scanner sc) {
        System.out.print("Enter room number to cancel booking: ");
        int roomNo = sc.nextInt();

        for (Room r : rooms) {
            if (r.roomNumber == roomNo && r.isBooked) {
                r.isBooked = false;
                removeBookingFromFile(roomNo);
                System.out.println("Booking cancelled successfully.");
                return;
            }
        }
        System.out.println("No booking found for this room.");
    }

    void viewBookings() {
        System.out.println("\n--- Booking Details ---");
        try {
            BufferedReader br = new BufferedReader(new FileReader("bookings.txt"));
            String line;
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
            br.close();
        } catch (IOException e) {
            System.out.println("No bookings found.");
        }
    }

    void saveBookingToFile(String name, int room, String cat, double amt) {
        try {
            FileWriter fw = new FileWriter("bookings.txt", true);
            fw.write("Customer: " + name + ", Room: " + room +
                    ", Category: " + cat + ", Paid: ₹" + amt + "\n");
            fw.close();
        } catch (IOException e) {
            System.out.println("Error saving booking.");
        }
    }

    void removeBookingFromFile(int roomNo) {
        try {
            File input = new File("bookings.txt");
            File temp = new File("temp.txt");

            BufferedReader br = new BufferedReader(new FileReader(input));
            FileWriter fw = new FileWriter(temp);

            String line;
            while ((line = br.readLine()) != null) {
                if (!line.contains("Room: " + roomNo)) {
                    fw.write(line + "\n");
                }
            }

            br.close();
            fw.close();

            input.delete();
            temp.renameTo(input);

        } catch (IOException e) {
            System.out.println("Error cancelling booking.");
        }
    }
}

// Main class
public class HotelReservationSystem {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Hotel hotel = new Hotel();
        int choice;

        do {
            System.out.println("\n===== HOTEL RESERVATION SYSTEM =====");
            System.out.println("1. View Available Rooms");
            System.out.println("2. Book Room");
            System.out.println("3. Cancel Booking");
            System.out.println("4. View Booking Details");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    hotel.showAvailableRooms();
                    break;
                case 2:
                    hotel.bookRoom(sc);
                    break;
                case 3:
                    hotel.cancelBooking(sc);
                    break;
                case 4:
                    hotel.viewBookings();
                    break;
                case 0:
                    System.out.println("Thank you for using the system!");
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        } while (choice != 0);

        sc.close();
    }
}
