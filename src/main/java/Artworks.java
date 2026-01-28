import com.example.assignment4.ArtworkDAO;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class Artworks extends CulturalObject {

    private int year;
    private double price;

    public Artworks(String title, int year, double price) {
        super(title);
        this.year = year;
        this.price = price;
    }

    public int getYear() {
        return year;
    }

    public double getPrice() {
        return price;
    }

    @Override
    public double getScore() {
        return (2025 - year) + (price / 100000);
    }

    @Override
    public String toString() {
        return "Artwork → Title: " + name + ", Year: " + year + ", Price: $" + price;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Artworks)) return false;
        Artworks other = (Artworks) obj;
        return year == other.year && name.equals(other.name);
    }

    @Override
    public int hashCode() {
        return name.hashCode() + year;
    }

    @RestController
    public static class ArtworkController {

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
}

