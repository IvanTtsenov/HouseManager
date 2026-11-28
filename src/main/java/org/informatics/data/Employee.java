package org.informatics.data;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "employee")
@AttributeOverride(name = "id", column = @Column(name = "employee_id"))
@Getter
@Setter
public class Employee extends BaseEntity {

    @Column(name = "first_name", nullable = false, length = 45)
    private String firstName;

    @Column(name = "last_name", nullable = false, length = 45)
    private String lastName;

    @Column(name = "hire_date", nullable = false)
    private LocalDate hireDate;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "company_id", nullable = false)
    private Company company;

    /** Buildings this employee is responsible for (every building has exactly one employee). */
    @OneToMany(mappedBy = "employee")
    private Set<Building> buildings = new HashSet<>();
}
