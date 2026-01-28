package com.example.assignment4;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class ArtworkController {

    ArtworkDAO artworkDAO = new ArtworkDAO();

    @GetMapping("/artworks")
    public List<Artworks> getArtworks() {
        return artworkDAO.getAllArtworks();
    }
}
