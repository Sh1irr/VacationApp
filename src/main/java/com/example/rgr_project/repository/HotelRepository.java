package com.example.rgr_project.repository;

import com.example.rgr_project.entity.Hotel;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface HotelRepository extends JpaRepository<Hotel, Long> {
    List<Hotel> findByResortId(Long resortId);
}
