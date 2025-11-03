package model;



public class Room {
    private int roomId;
    private int hotelId;
    private String room_type;
    private double price;
    private boolean available_rooms;

    public Room(int roomId, int hotelId, String room_type, double price, boolean available_rooms) {

        this.roomId = roomId;
        this.hotelId=hotelId;
        this.room_type = room_type;
        this.price = price;
        this.available_rooms = available_rooms;
    }

    public int getRoomId() { return roomId; }

    public int getHotelId() {
        return hotelId;
    }

    public String getType() { return room_type; }
    public double getPrice() { return price; }
    public boolean isAvailable() { return available_rooms; }


    public int getId() { return 0;
    }
}
