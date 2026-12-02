package org.informatics.data;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Set;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "building")
@AttributeOverride(name = "id", column = @Column(name = "building_id"))
@Getter
@Setter
public class Building extends BaseEntity {

    @Column(name = "address", nullable = false, length = 255)
    private String address;

    @Column(name = "number_of_floors", nullable = false)
    private short numberOfFloors;

    @Column(name = "built_area", nullable = false, precision = 10, scale = 2)
    private BigDecimal builtArea;

    @Column(name = "common_area", nullable = false, precision = 10, scale = 2)
    private BigDecimal commonArea;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "employee_id", nullable = false)
    private Employee employee;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "company_id", nullable = false)
    private Company company;

    @OneToMany(mappedBy = "building", fetch = FetchType.LAZY, orphanRemoval = true)
    private Set<Apartment> apartments;

    @OneToMany(mappedBy = "building", fetch = FetchType.LAZY, orphanRemoval = true)
    private Set<Fees> fees;
}
