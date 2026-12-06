public class Room
{
    private int roomNumber;
    private String roomType;
    private int capacity;
    private double ratePerNight;
    private String status;

    public Room(int roomNumber, String roomType, int capacity, double ratePerNight) {
        this.roomNumber = roomNumber;
        this.roomType = roomType;
        this.capacity = capacity;
        this.ratePerNight = ratePerNight;
        this.status = "Vacant";
    }

    public int getRoomNumber() {
        return roomNumber;
    }

    public boolean isReserved() {
        return status.equals("Reserved");
    }

    public void reserve() {
        status = "Reserved";
    }

    public void displayInfo() {
        System.out.printf("%-5d %-16s %-4d %9.2f   %s%n", roomNumber, roomType, capacity, ratePerNight, status);
    }
}
