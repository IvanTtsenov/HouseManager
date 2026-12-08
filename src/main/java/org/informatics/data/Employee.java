package org.informatics.data;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

import java.time.LocalDate;
import java.util.Set;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "employee")
@AttributeOverride(name = "id", column = @Column(name = "employee_id"))
@Getter
@Setter
@ToString(callSuper = true)
@Builder
public class Employee extends BaseEntity {

    @NotBlank(message = "Employee must have a first name!")
    @Size(max=45, message = "First name has to be up to 45 characters!")
    @Column(name = "first_name", nullable = false, length = 45)
    private String firstName;

    @NotBlank(message = "Employee must have a last name!")
    @Size(max=45, message = "Last name has to be up to 45 characters!")
    @Column(name = "last_name", nullable = false, length = 45)
    private String lastName;

    @NotNull(message = "Employee must have a hire date!")
    @PastOrPresent(message = "Hire date must be in the present or past date!")
    @Column(name = "hire_date", nullable = false)
    private LocalDate hireDate;

    @ToString.Exclude
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "company_id", nullable = false)
    private Company company;

    @ToString.Exclude
    @OneToMany(mappedBy = "employee", fetch = FetchType.LAZY)
    private Set<Building> buildings;
}
