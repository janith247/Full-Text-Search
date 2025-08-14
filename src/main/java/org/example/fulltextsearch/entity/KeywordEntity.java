package org.example.fulltextsearch.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@Getter
@Setter
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "keyword")
@SuperBuilder(toBuilder = true)
public class KeywordEntity {

    @Id
    private Long id;

    @Column(nullable = false)
    private String name;

    private Boolean isActive;

}