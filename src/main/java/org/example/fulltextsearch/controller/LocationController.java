package org.example.fulltextsearch.controller;

import lombok.RequiredArgsConstructor;
import org.example.fulltextsearch.dto.LocationPreviewDto;
import org.example.fulltextsearch.dto.SearchResultDto;
import org.example.fulltextsearch.service.LocationService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/locations")
@RequiredArgsConstructor
public class LocationController {

    private final LocationService locationService;

    @GetMapping("/search")
    public ResponseEntity<List<SearchResultDto>> search(@RequestParam("q") String query) {
        List<SearchResultDto> results = locationService.searchLocations(query);
        return ResponseEntity.ok(results);
    }

    @GetMapping("/{id}")
    public ResponseEntity<LocationPreviewDto> getById(@PathVariable Long id) {
        LocationPreviewDto locationDetails = locationService.getLocationDetails(id);
        return ResponseEntity.ok(locationDetails);
    }
}