package com.example.rgr_project.repository;

import com.example.rgr_project.entity.Resort;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ResortRepository extends JpaRepository<Resort, Long> {
    List<Resort> findByCountryId(Long countryId);
}
