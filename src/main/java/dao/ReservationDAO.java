package dao;


import model.Reservation;
import db.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ReservationDAO {


    public boolean addReservation(Reservation reservation) {
        String query = "INSERT INTO reservations(room_id, customer_name, check_in, check_out, total_price) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setInt(1,reservation.getReservation_id());
            ps.setInt(2, reservation.getRoomId());
            ps.setDate(3, Date.valueOf(reservation.getCheckIn()));
            ps.setDate(4, Date.valueOf(reservation.getCheckOut()));
            ps.setDouble(5, reservation.getTotalCost());

            int rows = ps.executeUpdate();
            return rows > 0; // returns true if inserted

        } catch (Exception e) {
            System.out.println("Error Adding Reservation: " + e.getMessage());
            return false;
        }
    }

    // Fetch all reservations
    public List<Reservation> getAllReservations() {
        List<Reservation> reservationList = new ArrayList<>();
        String query = "SELECT * FROM reservations";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Reservation reservation = new Reservation(
                        rs.getInt("id"),
                        rs.getInt("room_id"),
                        rs.getDate("check_in").toLocalDate(),
                        rs.getDate("check_out").toLocalDate(),
                        rs.getDouble("total_price")
                );
                reservationList.add(reservation);
            }

        } catch (Exception e) {
            System.out.println("Error Fetching Reservations: " + e.getMessage());
        }
        return reservationList;
    }
}
