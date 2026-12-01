package org.informatics.data;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "company")
@AttributeOverride(name = "id", column = @Column(name = "company_id"))
@Getter
@Setter
public class Company extends BaseEntity {

    @Column(name = "name", nullable = false, length = 255)
    private String name;

    @OneToMany(mappedBy = "company", fetch = FetchType.LAZY, orphanRemoval = true)
    private Set<Employee> employees = new HashSet<>();

    @OneToMany(mappedBy = "company", fetch = FetchType.LAZY, orphanRemoval = true)
    private Set<Building> buildings = new HashSet<>();
}
