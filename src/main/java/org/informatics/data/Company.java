package org.informatics.data;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

import java.util.HashSet;
import java.util.Set;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "company")
@AttributeOverride(name = "id", column = @Column(name = "company_id"))
@Getter
@Setter
@ToString(callSuper = true)

public class Company extends BaseEntity {
    @NotBlank(message = "Company must have a name!")
    @Size(max = 255)
    @Column(name = "name", nullable = false, length = 255)
    private String name;

    @OneToMany(mappedBy = "company", fetch = FetchType.LAZY, orphanRemoval = true)
    private Set<Employee> employees;

    @OneToMany(mappedBy = "company", fetch = FetchType.LAZY, orphanRemoval = true)
    private Set<Building> buildings;
}
