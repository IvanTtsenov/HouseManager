package org.informatics.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@AllArgsConstructor
@Getter
@Setter
@ToString
public class ApartmentInfoDto {
    private long apartmentId;
    private short apartmentNumber;
    private long buildingId;
    private String buildingAddress;
    private long employeeId;
    private String employeeFirstName;
    private String employeeLastName;
    private long companyId;
    private String companyName;
}
