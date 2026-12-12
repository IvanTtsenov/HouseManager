package org.informatics.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@AllArgsConstructor
@Getter
@Setter
@ToString
public class EmployeeBuildingCountDto {
    private long employeeId;
    private String firstName;
    private String lastName;
    private long buildingCount;
}
