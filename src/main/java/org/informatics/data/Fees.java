package org.informatics.data;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "fees",
        uniqueConstraints = @UniqueConstraint(name = "from_date_UNIQUE",
                columnNames = {"building_id", "from_date"}))
@AttributeOverride(name = "id", column = @Column(name = "fee_id"))
@Getter
@Setter
public class Fees extends BaseEntity {

    @Column(name = "price_per_area", nullable = false, precision = 10, scale = 2)
    private BigDecimal pricePerArea;

    @Column(name = "elevator_fee", nullable = false, precision = 10, scale = 2)
    private BigDecimal elevatorFee;

    @Column(name = "pet_fee", nullable = false, precision = 10, scale = 2)
    private BigDecimal petFee;

    @Column(name = "from_date", nullable = false)
    private LocalDate fromDate;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "building_id", nullable = false)
    private Building building;
}
