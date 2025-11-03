package dao;

import db.DBConnection;
import model.Hotel;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class HotelDAO {

    public List<Hotel> getAllHotels() {
        List<Hotel> hotels = new ArrayList<>();
        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery("SELECT * FROM hotels")) {

            while (rs.next()) {
                hotels.add(new Hotel(rs.getInt("hotel_id"),
                        rs.getString("hotel_name"),
                        rs.getString("location")));
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return hotels;
    }
}
