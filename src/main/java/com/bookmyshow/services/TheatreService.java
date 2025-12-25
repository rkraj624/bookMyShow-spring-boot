package com.bookmyshow.services;

import com.bookmyshow.models.Theatre;
import com.bookmyshow.repositories.TheatreRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class TheatreService {

    private final TheatreRepository theatreRepository;

    public TheatreService(TheatreRepository theatreRepository) {
        this.theatreRepository = theatreRepository;
    }

    public Theatre createTheatre(Theatre theatre) {
        return theatreRepository.save(theatre);
    }

    public Optional<Theatre> getTheatreById(Long id) {
        return theatreRepository.findById(id);
    }

    public List<Theatre> getAllTheatres() {
        return theatreRepository.findAll();
    }

    public List<Theatre> getTheatresByCity(String city) {
        return theatreRepository.findByCity(city);
    }

    public List<Theatre> searchTheatresByName(String name) {
        return theatreRepository.findByNameContainingIgnoreCase(name);
    }

    public List<Theatre> searchTheatresByCityAndName(String city, String name) {
        return theatreRepository.findByCityAndNameContainingIgnoreCase(city, name);
    }

    public Theatre updateTheatre(Long id, Theatre theatreDetails) {
        Theatre theatre = theatreRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Theatre not found with id: " + id));

        theatre.setName(theatreDetails.getName());
        theatre.setAddress(theatreDetails.getAddress());
        theatre.setCity(theatreDetails.getCity());
        theatre.setPincode(theatreDetails.getPincode());

        return theatreRepository.save(theatre);
    }

    public void deleteTheatre(Long id) {
        Theatre theatre = theatreRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Theatre not found with id: " + id));
        theatreRepository.delete(theatre);
    }
}
