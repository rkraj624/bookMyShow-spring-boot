package com.bookmyshow.repositories;

import com.bookmyshow.Enums.ScreenType;
import com.bookmyshow.models.Screen;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ScreenRepository extends JpaRepository<Screen, Long> {

    List<Screen> findByTheatreId(Long theatreId);

    List<Screen> findByScreenType(ScreenType screenType);

    List<Screen> findByTheatreIdAndScreenType(Long theatreId, ScreenType screenType);
}
