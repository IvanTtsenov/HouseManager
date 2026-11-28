package org.informatics.data;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "fees",
        uniqueConstraints = @UniqueConstraint(name = "from_date_UNIQUE",
                columnNames = {"building_id", "from_date"}))
@AttributeOverride(name = "id", column = @Column(name = "fee_id"))
@Getter
@Setter
public class Fees extends BaseEntity {

    /** Tariff per square metre of apartment area. */
    @Column(name = "price_per_area", nullable = false, precision = 10, scale = 2)
    private BigDecimal pricePerArea;

    /** Extra amount per resident (older than 7) who uses the elevator. */
    @Column(name = "elevator_fee", nullable = false, precision = 10, scale = 2)
    private BigDecimal elevatorFee;

    /** Extra amount per pet that uses the common areas. */
    @Column(name = "pet_fee", nullable = false, precision = 10, scale = 2)
    private BigDecimal petFee;

    @Column(name = "from_date", nullable = false)
    private LocalDate fromDate;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "building_id", nullable = false)
    private Building building;
}
