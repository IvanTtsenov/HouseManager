package org.informatics.data;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "resident")
@AttributeOverride(name = "id", column = @Column(name = "resident_id"))
@Getter
@Setter
@ToString(callSuper = true)
@Builder
public class Resident extends BaseEntity {

    @NotBlank(message = "Resident must have a first name!")
    @Size(max = 45, message = "First name has to be up to 45 characters!")
    @Column(name = "first_name", nullable = false, length = 45)
    private String firstName;

    @NotBlank(message = "Resident must have a last name!")
    @Size(max = 45, message = "Last name has to be up to 45 characters!")
    @Column(name = "last_name", nullable = false, length = 45)
    private String lastName;

    @NotNull(message = "Resident must have a birth date!")
    @Past(message = "Birth date must be in the past!")
    @Column(name = "birth_date", nullable = false)
    private LocalDate birthDate;

    @Column(name = "use_elevator", nullable = false)
    private boolean useElevator;

    @ToString.Exclude
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "apartment_id", nullable = false)
    private Apartment apartment;
}