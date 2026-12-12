package org.informatics.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.math.BigDecimal;

@AllArgsConstructor
@Getter
@Setter
@ToString
public class ApartmentFeeDto {
    private long apartmentId;
    private long buildingId;
    private short floor;
    private short apartmentNumber;
    private BigDecimal amountDue;
}
