import java.util.Scanner;

public class ReservationApp
{
    static Scanner input = new Scanner(System.in);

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

    public static void main(String[] args) {
        Room[] rooms = new Room[6];
        rooms[0] = new Room(101, "Standard Single", 1, 800);
        rooms[1] = new Room(102, "Standard Double", 2, 1200);
        rooms[2] = new Room(103, "Standard Twin", 2, 1300);
        rooms[3] = new Room(201, "Deluxe King", 2, 2500);
        rooms[4] = new Room(202, "Deluxe Twin", 3, 2800);
        rooms[5] = new Room(203, "Deluxe Family", 4, 3500);

        int choice = -1;
        while (choice != 0) {
            System.out.println();
            System.out.println("dierhotel");
            System.out.println("[1] View rooms  [2] Reserve a room  [0] Exit");
            choice = readInt("Choose: ");

            if (choice == 1) {
                System.out.printf("%-5s %-16s %-4s %9s   %s%n", "Room", "Type", "Cap", "Rate", "Status");
                for (Room room : rooms) {
                    room.displayInfo();
                }
            } else if (choice == 2) {
                int roomNumber = readInt("Enter room number: ");
                boolean found = false;
                for (Room room : rooms) {
                    if (room.getRoomNumber() == roomNumber) {
                        found = true;
                        if (room.isReserved()) {
                            System.out.println("Room " + roomNumber + " is already reserved.");
                        } else {
                            room.reserve();
                            System.out.println("Room " + roomNumber + " is now Reserved.");
                        }
                    }
                }
                if (!found) {
                    System.out.println("Room " + roomNumber + " does not exist.");
                }
            } else if (choice == 0) {
                System.out.println("Goodbye!");
            } else {
                System.out.println("Invalid choice.");
            }
        }
    }
}
