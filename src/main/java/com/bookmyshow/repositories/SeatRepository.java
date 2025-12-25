package com.bookmyshow.repositories;

import com.bookmyshow.Enums.SeatType;
import com.bookmyshow.models.Seat;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SeatRepository extends JpaRepository<Seat, Long> {

    List<Seat> findByScreenId(Long screenId);

    List<Seat> findByScreenIdAndSeatType(Long screenId, SeatType seatType);

    List<Seat> findByScreenIdAndRowNumber(Long screenId, Integer rowNumber);
}
