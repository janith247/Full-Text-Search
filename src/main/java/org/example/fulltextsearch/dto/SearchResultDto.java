package org.example.fulltextsearch.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SearchResultDto {
    private Long id;
    private String name;
    private String categoryName;
    private String snippet; // For the highlighted search result summary
}
