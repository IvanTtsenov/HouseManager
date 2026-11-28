package org.informatics.data;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "apartment",
        uniqueConstraints = @UniqueConstraint(name = "apartment_number_UNIQUE",
                columnNames = {"building_id", "apartment_number"}))
@AttributeOverride(name = "id", column = @Column(name = "apartment_id"))
@Getter
@Setter
public class Apartment extends BaseEntity {

    @Column(name = "floor", nullable = false)
    private short floor;

    @Column(name = "apartment_number", nullable = false)
    private short apartmentNumber;

    @Column(name = "apartment_size", nullable = false, precision = 8, scale = 2)
    private BigDecimal apartmentSize;

    /** Number of pets that use the common areas. */
    @Column(name = "pets", nullable = false, columnDefinition = "int default 0")
    private int pets;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "building_id", nullable = false)
    private Building building;

    @OneToMany(mappedBy = "apartment")
    private Set<Resident> residents = new HashSet<>();

    /** Owner_has_Apartment join table (many-to-many). */
    @ManyToMany
    @JoinTable(name = "owner_has_apartment",
            joinColumns = @JoinColumn(name = "apartment_id"),
            inverseJoinColumns = @JoinColumn(name = "owner_id"))
    private Set<Owner> owners = new HashSet<>();
}
