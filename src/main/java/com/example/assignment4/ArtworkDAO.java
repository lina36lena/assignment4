package com.example.assignment4;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ArtworkDAO {

    public List<Artworks> getAllArtworks() {
        List<Artworks> list = new ArrayList<>();

        try {
            Connection conn = DatabaseConnection.getConnection();
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM artworks");

            while (rs.next()) {
                String title = rs.getString("title");
                int year = rs.getInt("year");
                double price = rs.getDouble("price");

                list.add(new Artworks(title, year, price));
            }

            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}
