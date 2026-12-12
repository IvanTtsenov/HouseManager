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
public class DueAmountDto {
    private long id;
    private String name;
    private BigDecimal totalDue;
}
