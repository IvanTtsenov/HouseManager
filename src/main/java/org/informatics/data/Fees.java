package org.informatics.data;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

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
@ToString(callSuper = true)
@Builder
public class Fees extends BaseEntity {

    @NotNull(message = "Price per area is required!")
    @DecimalMin(value = "0.01", message = "Price per area must be greater than 0!")
    @Column(name = "price_per_area", nullable = false, precision = 10, scale = 2)
    private BigDecimal pricePerArea;

    @NotNull(message = "Elevator fee is required!")
    @PositiveOrZero(message = "Elevator fee cannot be negative!")
    @Column(name = "elevator_fee", nullable = false, precision = 10, scale = 2)
    private BigDecimal elevatorFee;

    @NotNull(message = "Pet fee is required!")
    @PositiveOrZero(message = "Pet fee cannot be negative!")
    @Column(name = "pet_fee", nullable = false, precision = 10, scale = 2)
    private BigDecimal petFee;

    @NotNull(message = "Fees must have a start date!")
    @Column(name = "from_date", nullable = false)
    private LocalDate fromDate;

    @ToString.Exclude
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "building_id", nullable = false)
    private Building building;
}