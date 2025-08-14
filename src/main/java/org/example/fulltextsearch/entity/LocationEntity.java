package org.example.fulltextsearch.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.example.fulltextsearch.dto.SearchResultDto;

import java.util.Set;

// Add these two annotations HERE
@NamedNativeQuery(name = "Location.searchByQuery",
        query = "SELECT " +
                "    l.id as id, " +
                "    l.name as name, " +
                "    c.name as categoryName, " +
                "    ts_headline('english', l.initial_description || ' ' || l.full_description, to_tsquery('english', :query), " +
                "               'StartSel=<mark>, StopSel=</mark>, MaxWords=35, MinWords=15, ShortWord=3, HighlightAll=true') as snippet " +
                "FROM " +
                "    location l " +
                "JOIN " +
                "    category c ON l.category_id = c.id " +
                "WHERE " +
                "    l.is_active = true AND " +
                "    l.search_vector @@ to_tsquery('english', :query) " +
                "ORDER BY " +
                "    ts_rank(l.search_vector, to_tsquery('english', :query)) DESC",
        resultSetMapping = "Mapping.SearchResultDto")
@SqlResultSetMapping(name = "Mapping.SearchResultDto",
        classes = @ConstructorResult(targetClass = SearchResultDto.class,
                columns = {
                        @ColumnResult(name = "id", type = Long.class),
                        @ColumnResult(name = "name", type = String.class),
                        @ColumnResult(name = "categoryName", type = String.class),
                        @ColumnResult(name = "snippet", type = String.class)
                }))

@Getter
@Setter
@Entity
@Table(name = "location")
public class LocationEntity {

    @Id
    private Long id;

    private String name;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "category_id")
    private CategoryEntity category;

    private String subtitles;

    private String catchline;

    @Column(length = 1000)
    private String initialDescription;

    @Column(length = 10000)
    private String fullDescription;

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(name = "location_keywords",
            joinColumns = @JoinColumn(name = "location_entity_id"),
            inverseJoinColumns = @JoinColumn(name = "keywords_id"))
    private Set<KeywordEntity> keywords;

    private Boolean isActive;

}
