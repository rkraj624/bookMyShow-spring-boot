package com.bookmyshow.services;

import com.bookmyshow.Enums.ScreenType;
import com.bookmyshow.models.Screen;
import com.bookmyshow.models.Theatre;
import com.bookmyshow.repositories.ScreenRepository;
import com.bookmyshow.repositories.TheatreRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class ScreenService {

    private final ScreenRepository screenRepository;
    private final TheatreRepository theatreRepository;

    public ScreenService(ScreenRepository screenRepository, TheatreRepository theatreRepository) {
        this.screenRepository = screenRepository;
        this.theatreRepository = theatreRepository;
    }

    public Screen createScreen(Long theatreId, Screen screen) {
        Theatre theatre = theatreRepository.findById(theatreId)
                .orElseThrow(() -> new RuntimeException("Theatre not found with id: " + theatreId));

        screen.setTheatre(theatre);
        return screenRepository.save(screen);
    }

    public Optional<Screen> getScreenById(Long id) {
        return screenRepository.findById(id);
    }

    public List<Screen> getAllScreens() {
        return screenRepository.findAll();
    }

    public List<Screen> getScreensByTheatreId(Long theatreId) {
        return screenRepository.findByTheatreId(theatreId);
    }

    public List<Screen> getScreensByScreenType(ScreenType screenType) {
        return screenRepository.findByScreenType(screenType);
    }

    public List<Screen> getScreensByTheatreIdAndScreenType(Long theatreId, ScreenType screenType) {
        return screenRepository.findByTheatreIdAndScreenType(theatreId, screenType);
    }

    public Screen updateScreen(Long id, Screen screenDetails) {
        Screen screen = screenRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Screen not found with id: " + id));

        screen.setName(screenDetails.getName());
        screen.setTotalRows(screenDetails.getTotalRows());
        screen.setTotalColumns(screenDetails.getTotalColumns());
        screen.setScreenType(screenDetails.getScreenType());

        return screenRepository.save(screen);
    }

    public void deleteScreen(Long id) {
        Screen screen = screenRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Screen not found with id: " + id));
        screenRepository.delete(screen);
    }
}
