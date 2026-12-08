package rooms;

public class StandardRoom extends Room
{
    private double extraBedFee = 250;

    public StandardRoom(int roomNumber, String roomType, int capacity, double ratePerNight) {
        super(roomNumber, roomType, capacity, ratePerNight);
    }

    @Override
    public double computeCost(int nights, int guests) {
        int extraGuests = guests - 2;
        if (extraGuests < 0) {
            extraGuests = 0;
        }
        return getRatePerNight() * nights + extraBedFee * extraGuests * nights;
    }
}
