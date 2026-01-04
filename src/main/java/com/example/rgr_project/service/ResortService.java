package com.example.rgr_project.service;

import com.example.rgr_project.entity.Resort;
import com.example.rgr_project.repository.ResortRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ResortService {

    private final ResortRepository resortRepository;

    public List<Resort> getAllResorts() {
        return resortRepository.findAll();
    }

    public List<Resort> getResortsByCountryId(Long countryId) {
        return resortRepository.findByCountryId(countryId);
    }

    public Resort getResortById(Long id) {
        return resortRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Resort not found"));
    }

    public Resort saveResort(Resort resort) {
        return resortRepository.save(resort);
    }

    public void deleteResort(Long id) {
        resortRepository.deleteById(id);
    }
}
