package rooms;

public class DeluxeRoom extends Room
{
    private double breakfastFee = 150;
    private double extraBedFee = 350;

    public DeluxeRoom(int roomNumber, String roomType, int capacity, double ratePerNight) {
        super(roomNumber, roomType, capacity, ratePerNight);
    }

    @Override
    public double computeCost(int nights, int guests) {
        int extraGuests = guests - 2;
        if (extraGuests < 0) {
            extraGuests = 0;
        }
        return getRatePerNight() * nights
                + breakfastFee * guests * nights
                + extraBedFee * extraGuests * nights;
    }
}
