package org.example.fulltextsearch.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.fulltextsearch.entity.KeywordEntity;
import org.example.fulltextsearch.entity.LocationEntity;

import java.util.Set;
import java.util.stream.Collectors;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LocationPreviewDto {
    private Long id;
    private String name;
    private String categoryName;
    private String subtitles;
    private String catchline;
    private String initialDescription;
    private String fullDescription;
    private Set<String> keywords;

    // Factory method to convert an Entity to a DTO
    public static LocationPreviewDto fromEntity(LocationEntity entity) {
        return new LocationPreviewDto(
                entity.getId(),
                entity.getName(),
                entity.getCategory() != null ? entity.getCategory().getName() : null,
                entity.getSubtitles(),
                entity.getCatchline(),
                entity.getInitialDescription(),
                entity.getFullDescription(),
                entity.getKeywords().stream().map(KeywordEntity::getName).collect(Collectors.toSet())
        );
    }
}
