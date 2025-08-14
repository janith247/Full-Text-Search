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
@Table(name = "category")
@SuperBuilder(toBuilder = true)

public class CategoryEntity{

    @Id
    private Long id;

    @Column(nullable = false)
    private String name;

    private Boolean isActive;

}
