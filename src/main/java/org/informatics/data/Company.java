package org.informatics.data;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

import java.util.Set;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "company")
@AttributeOverride(name = "id", column = @Column(name = "company_id"))
@Getter
@Setter
@ToString(callSuper = true)
@Builder
public class Company extends BaseEntity {

    @NotBlank(message = "Company must have a name!")
    @Size(max = 255, message = "Company name has to be up to 255 characters!")
    @Column(name = "name", nullable = false, length = 255)
    private String name;

    @ToString.Exclude
    @OneToMany(mappedBy = "company", fetch = FetchType.LAZY, orphanRemoval = true)
    private Set<Employee> employees;

    @ToString.Exclude
    @OneToMany(mappedBy = "company", fetch = FetchType.LAZY, orphanRemoval = true)
    private Set<Building> buildings;
}