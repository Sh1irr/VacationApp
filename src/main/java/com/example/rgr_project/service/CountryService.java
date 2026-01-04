package com.example.rgr_project.service;

import com.example.rgr_project.entity.Country;
import lombok.extern.slf4j.Slf4j;
import com.example.rgr_project.repository.CountryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class CountryService {

    private final CountryRepository countryRepository;

    public List<Country> getAllCountries() {
        log.info("Fetching all countries");
        return countryRepository.findAll();
    }

    public void saveCountry(Country country) {
        log.info("Saving new country: {}", country.getName());
        countryRepository.save(country);
    }

    public Country getCountryById(Long id) {
        return countryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Country not found with id: " + id));
    }
    public void deleteCountry(Long id) {
        log.warn("Deleting country with id: {}", id);
        countryRepository.deleteById(id);
    }
}
