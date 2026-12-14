package org.informatics.dto;

import lombok.*;

import java.math.BigDecimal;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString
public class ApartmentPaidDto {
    private long apartmentId;
    private short apartmentNumber;
    private String buildingAddress;
    private BigDecimal totalPaid;
}