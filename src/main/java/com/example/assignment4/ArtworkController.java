package com.example.assignment4; // <- важно, чтобы совпадало с остальными классами

import com.example.assignment4.ArtworkDAO;
import com.example.assignment4.Artworks;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

@RestController
public class ArtworkController {

    private final ArtworkDAO artworkDAO = new ArtworkDAO();

    @GetMapping("/artworks")
    public List<Artworks> getAllArtworks() {
        List<Artworks> artworks = new ArrayList<>();
        try {
            ResultSet rs = artworkDAO.readArtworksResultSet();
            while (rs.next()) {
                String title = rs.getString("title");
                int year = rs.getInt("year");
                double price = rs.getDouble("price");
                artworks.add(new Artworks(title, year, price));
            }
            rs.getStatement().getConnection().close(); // закрываем соединение
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return artworks;
    }
}
