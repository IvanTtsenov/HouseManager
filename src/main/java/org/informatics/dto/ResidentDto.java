package org.informatics.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.time.LocalDate;

@AllArgsConstructor
@Getter
@Setter
@ToString
public class ResidentDto {
    private long residentId;
    private String firstName;
    private String lastName;
    private LocalDate birthDate;
    private boolean useElevator;
    private short apartmentNumber;
    private String buildingAddress;
}
