package app;

import contracts.Reservable;
import rooms.DeluxeRoom;
import rooms.Room;
import rooms.StandardRoom;
import java.util.Scanner;

public class ReservationApp
{
    static Scanner input = new Scanner(System.in);

    static String line = "+----------------------------------------+";

    public static void printRow(String text) {
        System.out.printf("| %-38s |%n", text);
    }

    public static void printCenter(String text) {
        int left = (38 - text.length()) / 2;
        int right = 38 - text.length() - left;
        System.out.println("| " + " ".repeat(left) + text + " ".repeat(right) + " |");
    }

    public static int readInt(String message) {
        while (true) {
            System.out.print(message);
            try {
                return Integer.parseInt(input.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a number.");
            }
        }
    }

    public static boolean hasDigit(String text) {
        for (char c : text.toCharArray()) {
            if (Character.isDigit(c)) {
                return true;
            }
        }
        return false;
    }

    public static Room findRoom(Room[] rooms, int roomNumber) {
        for (Room room : rooms) {
            if (room.getRoomNumber() == roomNumber) {
                return room;
            }
        }
        return null;
    }

    public static void listRooms(Room[] rooms) {
        System.out.println(line);
        printCenter("ROOM LIST");
        System.out.println(line);
        System.out.printf("%-5s %-16s %-4s %9s   %s%n", "Room", "Type", "Cap", "Rate", "Status");
        for (Room room : rooms) {
            room.displayInfo();
        }
    }

    public static void reserveRoom(Room[] rooms) {
        listRooms(rooms);
        Room room;
        while (true) {
            int roomNumber = readInt("Enter room number (0 to cancel): ");
            if (roomNumber == 0) {
                return;
            }
            room = findRoom(rooms, roomNumber);
            if (room == null) {
                System.out.println("Room " + roomNumber + " does not exist.");
            } else if (room.isReserved()) {
                System.out.println("Room " + roomNumber + " is already reserved.");
            } else {
                break;
            }
        }

        String guestName = "";
        while (guestName.isEmpty()) {
            System.out.print("Guest name: ");
            guestName = input.nextLine().trim();
            if (guestName.isEmpty()) {
                System.out.println("Name cannot be empty.");
            } else if (hasDigit(guestName)) {
                System.out.println("Name cannot contain numbers.");
                guestName = "";
            }
        }

        int guests = readInt("Number of guests: ");
        while (guests < 1 || guests > room.getCapacity()) {
            System.out.println("This room fits 1 to " + room.getCapacity() + " guests.");
            guests = readInt("Number of guests: ");
        }

        int nights = readInt("Number of nights: ");
        while (nights < 1) {
            System.out.println("Nights must be at least 1.");
            nights = readInt("Number of nights: ");
        }

        double roomCost = room.getRatePerNight() * nights;
        double total = room.computeCost(nights, guests);

        System.out.println();
        System.out.println(line);
        printCenter("CONFIRM RESERVATION");
        System.out.println(line);
        printRow("Room number : " + room.getRoomNumber() + " (" + room.getRoomType() + ")");
        printRow("Guest name  : " + guestName);
        printRow("Nights      : " + nights);
        printRow("Guests      : " + guests);
        printRow("Total       : PHP " + String.format("%,.2f", total));
        System.out.println(line);

        String answer = "";
        while (!answer.equals("Y") && !answer.equals("N")) {
            System.out.print("Confirm reservation? (Y/N): ");
            answer = input.nextLine().trim().toUpperCase();
        }
        if (answer.equals("N")) {
            System.out.println("Reservation cancelled.");
            return;
        }

        Reservable reservable = room;
        reservable.reserve(guestName);

        System.out.println();
        System.out.println(line);
        printCenter("RESERVATION RECEIPT");
        System.out.println(line);
        printRow("Room        : " + room.getRoomNumber() + " (" + room.getRoomType() + ")");
        printRow("Guest       : " + guestName + " (" + guests + " guest/s)");
        printRow("Room cost   : PHP " + String.format("%,.2f", roomCost));
        printRow("Extras      : PHP " + String.format("%,.2f", total - roomCost));
        printRow("TOTAL       : PHP " + String.format("%,.2f", total));
        System.out.println(line);
        printCenter("Room " + room.getRoomNumber() + " is now Reserved.");
        printCenter("Thank you!");
        System.out.println(line);
    }

    public static void checkOutRoom(Room[] rooms) {
        int roomNumber = readInt("Enter room number to check out: ");
        Room room = findRoom(rooms, roomNumber);
        if (room == null) {
            System.out.println("Room " + roomNumber + " does not exist.");
        } else if (!room.isReserved()) {
            System.out.println("Room " + roomNumber + " is not reserved.");
        } else {
            Reservable reservable = room;
            reservable.checkOut();
            System.out.println("Room " + roomNumber + " is now Vacant.");
        }
    }

    public static void main(String[] args) {
        Room[] rooms = new Room[12];
        rooms[0] = new StandardRoom(101, "Standard Single", 1, 800);
        rooms[1] = new StandardRoom(102, "Standard Double", 2, 1200);
        rooms[2] = new StandardRoom(103, "Standard Twin", 2, 1300);
        rooms[3] = new StandardRoom(104, "Standard Family", 4, 1800);
        rooms[4] = new StandardRoom(105, "Standard Double", 2, 1200);
        rooms[5] = new StandardRoom(106, "Standard Twin", 2, 1300);
        rooms[6] = new DeluxeRoom(201, "Deluxe King", 2, 2500);
        rooms[7] = new DeluxeRoom(202, "Deluxe Twin", 3, 2800);
        rooms[8] = new DeluxeRoom(203, "Deluxe Family", 4, 3500);
        rooms[9] = new DeluxeRoom(204, "Deluxe Suite", 4, 4200);
        rooms[10] = new DeluxeRoom(205, "Deluxe King", 2, 2500);
        rooms[11] = new DeluxeRoom(206, "Executive Suite", 5, 5200);

        rooms[11] = new DeluxeRoom(207, "Executive Suite", 5, 5200);

        rooms[3].reserve("Carlito's Andaya");
        rooms[11].reserve("Mr. Diddy");

        System.out.println(line);
        printCenter("WELCOME TO");
        printCenter("DIERSHADE MANOR");
        printCenter("Rest well. Stay in style.");
        System.out.println(line);

        int choice = -1;
        while (choice != 0) {
            System.out.println();
            System.out.println(line);
            printCenter("DIERSHADE MANOR");
            System.out.println(line);
            printRow("[1] View rooms");
            printRow("[2] Reserve a room");
            printRow("[3] Check out");
            printRow("[0] Exit");
            System.out.println(line);
            choice = readInt("Choose: ");

            if (choice == 1) {
                listRooms(rooms);
            } else if (choice == 2) {
                reserveRoom(rooms);
            } else if (choice == 3) {
                checkOutRoom(rooms);
            } else if (choice == 0) {
                System.out.println("Thank you for staying at Diershade Manor!");
            } else {
                System.out.println("Invalid choice.");
            }
        }
    }
}
