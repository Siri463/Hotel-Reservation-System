package service;

import model.Room;
import model.Reservation;
import dao.RoomDAO;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.*;

public class ReservationService {

    private RoomDAO roomDAO = new RoomDAO();
    private List<Reservation> reservationList = new ArrayList<>();

    public double bookRooms(int hotelId, String customer, int count, Scanner sc) {

        List<Room> rooms = roomDAO.getRoomsByHotelId(hotelId);
        double totalCost = 0;

        for (int i = 1; i <= count; i++) {

            System.out.println("\n--- Room " + i + " Booking ---");
            System.out.print("Enter Room ID: ");
            int roomId = sc.nextInt();
            sc.nextLine();

            Room selectedRoom = rooms.stream()
                    .filter(r -> r.getRoomId() == roomId && r.isAvailable())
                    .findFirst()
                    .orElse(null);

            if (selectedRoom == null) {
                System.out.println(" Room Not Available! Try again.");
                i--;
                continue;
            }

            System.out.print("Enter Check-In Date (YYYY-MM-DD): ");
            LocalDate checkIn = LocalDate.parse(sc.nextLine());

            System.out.print("Enter Check-Out Date (YYYY-MM-DD): ");
            LocalDate checkOut = LocalDate.parse(sc.nextLine());

            long days = ChronoUnit.DAYS.between(checkIn, checkOut);
            double cost = days * selectedRoom.getPrice();
            totalCost += cost;

            int reservation_id = 0;
            reservationList.add(new Reservation(reservation_id,roomId, checkIn, checkOut, cost));

            System.out.println("Room " + roomId + " reserved!");
            System.out.println("Days: " + days + " | Cost: ₹" + cost);
        }

        return totalCost;
    }

    public List<Reservation> getReservations() {
        return reservationList;
    }
}
