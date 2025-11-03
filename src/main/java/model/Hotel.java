package model;


public class Hotel {
    private int hotelId;
    private String hotel_name;
    private String location;

    public Hotel(int hotelId, String hotel_name, String location) {
        this.hotelId = hotelId;
        this.hotel_name = hotel_name;
        this.location = location;
    }

    public int getHotelId() { return hotelId; }
    public String getName() { return hotel_name; }
    public String getCity() { return location; }
}
