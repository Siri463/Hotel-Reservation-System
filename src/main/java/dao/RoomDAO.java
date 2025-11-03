package dao;


import db.DBConnection;
import exceptions.InvalidInputException;
import exceptions.RoomNotAvailableException;
import model.Room;
import java.sql.*;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

public class RoomDAO {

    public List<Room> getRoomsByHotelId(int hotelId) {
        List<Room> rooms = new ArrayList<>();
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement("SELECT * FROM rooms WHERE hotel_id=?")) {

            ps.setInt(1, hotelId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                rooms.add(new Room(rs.getInt("room_id"),
                        rs.getInt("hotel_id"), rs.getString("room_type"),
                        rs.getDouble("price"),
                        rs.getBoolean("available_rooms")));
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return rooms;
    }
    public Room getRoomById(int roomId) throws InvalidInputException,RoomNotAvailableException {
        Connection conn = DBConnection.getConnection();
        Room room = null;

        try {
            String sql = "SELECT * FROM rooms WHERE room_id = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, roomId);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                room = new Room(
                        rs.getInt("room_id"),
                        rs.getInt("hotel_id"),
                        rs.getString("room_type"),
                        rs.getDouble("price"),
                        rs.getBoolean("available_rooms")
                );
            } else {

                throw new RoomNotAvailableException("Room not found!");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return room;
    }
}



