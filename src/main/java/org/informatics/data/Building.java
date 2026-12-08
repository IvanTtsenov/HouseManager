package org.informatics.data;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

import java.math.BigDecimal;
import java.util.Set;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "building")
@AttributeOverride(name = "id", column = @Column(name = "building_id"))
@Getter
@Setter
@ToString(callSuper = true)
@Builder
public class Building extends BaseEntity {

    @NotBlank(message = "Building must have an address!")
    @Size(max = 255, message = "Address has to be up to 255 characters!")
    @Column(name = "address", nullable = false, length = 255)
    private String address;

    @Positive(message = "Building must have at least one floor!")
    @Column(name = "number_of_floors", nullable = false)
    private short numberOfFloors;

    @NotNull(message = "Building must have a built area!")
    @DecimalMin(value = "0.01", message = "Built area must be greater than 0!")
    @Column(name = "built_area", nullable = false, precision = 10, scale = 2)
    private BigDecimal builtArea;

    @NotNull(message = "Building must have a common area!")
    @PositiveOrZero(message = "Common area cannot be negative!")
    @Column(name = "common_area", nullable = false, precision = 10, scale = 2)
    private BigDecimal commonArea;

    @ToString.Exclude
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "employee_id", nullable = false)
    private Employee employee;

    @ToString.Exclude
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "company_id", nullable = false)
    private Company company;

    @ToString.Exclude
    @OneToMany(mappedBy = "building", fetch = FetchType.LAZY, orphanRemoval = true)
    private Set<Apartment> apartments;

    @ToString.Exclude
    @OneToMany(mappedBy = "building", fetch = FetchType.LAZY, orphanRemoval = true)
    private Set<Fees> fees;
}