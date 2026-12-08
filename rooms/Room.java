package rooms;

import contracts.Reservable;

public abstract class Room implements Reservable
{
    private int roomNumber;
    private String roomType;
    private int capacity;
    private double ratePerNight;
    private String status;
    private String guestName;

    public Room(int roomNumber, String roomType, int capacity, double ratePerNight) {
        this.roomNumber = roomNumber;
        this.roomType = roomType;
        this.capacity = capacity;
        this.ratePerNight = ratePerNight;
        this.status = "Vacant";
        this.guestName = "";
    }

    public int getRoomNumber() {
        return roomNumber;
    }

    public String getRoomType() {
        return roomType;
    }

    public int getCapacity() {
        return capacity;
    }

    public double getRatePerNight() {
        return ratePerNight;
    }

    public boolean isReserved() {
        return status.equals("Reserved");
    }

    @Override
    public void reserve(String guestName) {
        this.guestName = guestName;
        this.status = "Reserved";
    }

    @Override
    public void checkOut() {
        this.guestName = "";
        this.status = "Vacant";
    }

    public void displayInfo() {
        System.out.printf("%-5d %-16s %-4d %9.2f   %s", roomNumber, roomType, capacity, ratePerNight, status);
        if (isReserved()) {
            System.out.print(" (" + guestName + ")");
        }
        System.out.println();
    }

    public abstract double computeCost(int nights, int guests);
}
