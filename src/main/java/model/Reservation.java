package model;


import java.time.LocalDate;

public class Reservation {

    private int reservation_Id;
    private int roomId;
    private LocalDate checkIn;
    private LocalDate checkOut;
    private double totalCost;

    public Reservation(int reservation_Id, int room_id, LocalDate checkIn, LocalDate checkOut, double totalCost) {
        this.reservation_Id=reservation_Id;
        this.roomId = roomId;
        this.checkIn = checkIn;
        this.checkOut = checkOut;
        this.totalCost = totalCost;
    }

    public int getRoomId() { return roomId; }
    public double getTotalCost() { return totalCost; }

    public int getReservation_id() { return reservation_Id;
    }


    public LocalDate getCheckIn() { return checkIn;
    }

    public LocalDate getCheckOut() { return checkOut;
    }



}
