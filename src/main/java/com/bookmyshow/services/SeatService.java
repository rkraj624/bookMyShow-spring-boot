package com.bookmyshow.services;

import com.bookmyshow.Enums.SeatType;
import com.bookmyshow.models.Screen;
import com.bookmyshow.models.Seat;
import com.bookmyshow.repositories.ScreenRepository;
import com.bookmyshow.repositories.SeatRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class SeatService {

    private final SeatRepository seatRepository;
    private final ScreenRepository screenRepository;

    public SeatService(SeatRepository seatRepository, ScreenRepository screenRepository) {
        this.seatRepository = seatRepository;
        this.screenRepository = screenRepository;
    }

    public Seat createSeat(Long screenId, Seat seat) {
        Screen screen = screenRepository.findById(screenId)
                .orElseThrow(() -> new RuntimeException("Screen not found with id: " + screenId));

        seat.setScreen(screen);
        return seatRepository.save(seat);
    }

    public List<Seat> createSeatsForScreen(Long screenId, List<Seat> seats) {
        Screen screen = screenRepository.findById(screenId)
                .orElseThrow(() -> new RuntimeException("Screen not found with id: " + screenId));

        seats.forEach(seat -> seat.setScreen(screen));
        return seatRepository.saveAll(seats);
    }

    public Optional<Seat> getSeatById(Long id) {
        return seatRepository.findById(id);
    }

    public List<Seat> getAllSeats() {
        return seatRepository.findAll();
    }

    public List<Seat> getSeatsByScreenId(Long screenId) {
        return seatRepository.findByScreenId(screenId);
    }

    public List<Seat> getSeatsByScreenIdAndSeatType(Long screenId, SeatType seatType) {
        return seatRepository.findByScreenIdAndSeatType(screenId, seatType);
    }

    public List<Seat> getSeatsByScreenIdAndRowNumber(Long screenId, Integer rowNumber) {
        return seatRepository.findByScreenIdAndRowNumber(screenId, rowNumber);
    }

    public Seat updateSeat(Long id, Seat seatDetails) {
        Seat seat = seatRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Seat not found with id: " + id));

        seat.setSeatNumber(seatDetails.getSeatNumber());
        seat.setRowNumber(seatDetails.getRowNumber());
        seat.setColumnNumber(seatDetails.getColumnNumber());
        seat.setSeatType(seatDetails.getSeatType());

        return seatRepository.save(seat);
    }

    public void deleteSeat(Long id) {
        Seat seat = seatRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Seat not found with id: " + id));
        seatRepository.delete(seat);
    }

    public void deleteAllSeatsByScreenId(Long screenId) {
        List<Seat> seats = seatRepository.findByScreenId(screenId);
        seatRepository.deleteAll(seats);
    }
}
