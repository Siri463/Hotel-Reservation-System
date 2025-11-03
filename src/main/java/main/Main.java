package main;
import dao.HotelDAO;
import dao.RoomDAO;
import model.Hotel;
import model.Room;
import model.Reservation;
import service.ReservationService;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        HotelDAO hotelDAO = new HotelDAO();
        RoomDAO roomDAO = new RoomDAO();
        ReservationService reservationService = new ReservationService();

        System.out.println("---- ******* Available Hotels ********----");
        List<Hotel> hotels = hotelDAO.getAllHotels();

        System.out.println("---------------------------------------------------------");
        System.out.println("| Hotel ID | Hotel Name       | Location        |");
        System.out.println("---------------------------------------------------------");

        for (Hotel h : hotels) {
            System.out.printf("| %-8d | %-15s | %-10s |\n",
                    h.getHotelId(), h.getName(), h.getCity());
        }
        System.out.println("---------------------------------------------------------");

        System.out.print("\nChoose Hotel ID: ");
        int hotelId = sc.nextInt();
        sc.nextLine();

        System.out.println("---- ******* Available Rooms ********----");
        System.out.println("\n---------------------------------------------------------");
        System.out.println("| ID  | Room Type        | Price | Available |");
        System.out.println("---------------------------------------------------------");

        List<Room> rooms = roomDAO.getRoomsByHotelId(hotelId);
        for (Room r : rooms) {
            System.out.printf("| %-3d | %-15s | %-5.0f | %-9s |\n",
                    r.getRoomId(), r.getType(), r.getPrice(),
                    r.isAvailable() ? "Yes" : "No");
        }
        System.out.println("---------------------------------------------------------");

        System.out.print("\nHow many rooms do you want to book? ");
        int count = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Customer Name: ");
        String customer = sc.nextLine();

        double totalCost = reservationService.bookRooms(hotelId, customer, count, sc);

        System.out.println("\n---------------------------------------------------------");
        System.out.println("Booking Confirmed Successfully!");
        System.out.println("---------------------------------------------------------");

        System.out.println("\nBilling Summary:");
        for (Reservation r : reservationService.getReservations()) {
            System.out.println("Room " + " : " + r.getTotalCost());
        }

        System.out.println("---------------------------------------------------------");
        System.out.println("TOTAL PRICE TO PAY: " + totalCost);
        System.out.println("---------------------------------------------------------");

        System.out.println("\n Thank you! Have a pleasant stay!");
        sc.close();
    }
}
