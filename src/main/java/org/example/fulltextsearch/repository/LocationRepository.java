package org.example.fulltextsearch.repository;

import org.example.fulltextsearch.dto.SearchResultDto;
import org.example.fulltextsearch.entity.LocationEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LocationRepository extends JpaRepository<LocationEntity, Long> {

    // This is the native query that uses PostgreSQL's full-text search capabilities
    @Query(nativeQuery = true, name = "Location.searchByQuery")
    List<SearchResultDto> searchByQuery(@Param("query") String query);

}

// Define the mapping for the native query result in LocationEntity or a separate configuration
// For simplicity, we can define it directly on the entity.
// Add this inside the LocationEntity class:
/*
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
                        @ColumnResult(name = "name"),
                        @ColumnResult(name = "categoryName"),
                        @ColumnResult(name = "snippet")
                }))
*/
// Note: To keep LocationEntity clean, I'll place the NamedNativeQuery definition here for reference,
// but it should be added to the LocationEntity.java file.
// The query uses `@@` for matching, `ts_rank` for relevance, and `ts_headline` for snippets.