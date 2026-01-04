package com.example.rgr_project.repository;

import com.example.rgr_project.entity.Country;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CountryRepository extends JpaRepository<Country, Long> {
}
