package org.example.fulltextsearch.service;

import jakarta.persistence.EntityNotFoundException;
import org.example.fulltextsearch.dto.LocationPreviewDto;
import org.example.fulltextsearch.dto.SearchResultDto;
import org.example.fulltextsearch.repository.LocationRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class LocationService {

    private final LocationRepository locationRepository;

    public LocationService(LocationRepository locationRepository) {
        this.locationRepository = locationRepository;
    }

    @Transactional(readOnly = true)
    public List<SearchResultDto> searchLocations(String rawQuery) {
        if (rawQuery == null || rawQuery.trim().isEmpty()) {
            return List.of();
        }
        // Process the raw query to be compatible with to_tsquery's '&' (AND) operator
        String processedQuery = Arrays.stream(rawQuery.trim().split("\\s+"))
                .filter(s -> !s.isEmpty())
                .collect(Collectors.joining(" & "));

        return locationRepository.searchByQuery(processedQuery);
    }

    @Transactional(readOnly = true)
    public LocationPreviewDto getLocationDetails(Long id) {
        return locationRepository.findById(id)
                .map(LocationPreviewDto::fromEntity)
                .orElseThrow(() -> new EntityNotFoundException("Location not found with id: " + id));
    }
}