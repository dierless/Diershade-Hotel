package contracts;

public interface Reservable
{
    void reserve(String guestName);
    void checkOut();
}
