package org.informatics.data;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

import java.math.BigDecimal;
import java.util.Set;

@Entity
@Table(name = "apartment",
        uniqueConstraints = @UniqueConstraint(name = "apartment_number_UNIQUE",
                columnNames = {"building_id", "apartment_number"}))
@AttributeOverride(name = "id", column = @Column(name = "apartment_id"))
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString(callSuper = true)
@Builder
public class Apartment extends BaseEntity {

    @Min(value = 0, message = "Floor cannot be negative!")
    @Column(name = "floor", nullable = false)
    private short floor;

    @Positive(message = "Apartment number must be a positive number!")
    @Column(name = "apartment_number", nullable = false)
    private short apartmentNumber;

    @NotNull(message = "Apartment must have a size!")
    @DecimalMin(value = "1.00", message = "Apartment size must be at least 1.00 sq.m!")
    @Column(name = "apartment_size", nullable = false, precision = 8, scale = 2)
    private BigDecimal apartmentSize;

    @Min(value = 0, message = "Number of pets cannot be negative!")
    @Column(name = "pets", nullable = false)
    private int pets;

    @Builder.Default
    @NotNull(message = "Total paid cannot be empty!")
    @Column(name = "total_paid", nullable = false, precision = 8, scale = 2)
    private BigDecimal totalPaid = BigDecimal.ZERO;

    @ToString.Exclude
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "building_id", nullable = false)
    private Building building;

    @ToString.Exclude
    @OneToMany(mappedBy = "apartment", fetch = FetchType.LAZY, orphanRemoval = true)
    private Set<Resident> residents;

    @ToString.Exclude
    @ManyToMany(fetch = FetchType.LAZY, cascade = CascadeType.PERSIST)
    private Set<Owner> owners;
}