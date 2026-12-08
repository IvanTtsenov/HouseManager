package org.informatics.data;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

import java.util.Set;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "owner")
@AttributeOverride(name = "id", column = @Column(name = "owner_id"))
@Getter
@Setter
@ToString(callSuper = true)
@Builder
public class Owner extends BaseEntity {

    @NotBlank(message = "Owner must have a first name!")
    @Size(max = 45, message = "First name has to be up to 45 characters!")
    @Column(name = "first_name", nullable = false, length = 45)
    private String firstName;

    @NotBlank(message = "Owner must have a last name!")
    @Size(max = 45, message = "Last name has to be up to 45 characters!")
    @Column(name = "last_name", nullable = false, length = 45)
    private String lastName;

    @ToString.Exclude
    @ManyToMany(mappedBy = "owners", fetch = FetchType.LAZY, cascade = CascadeType.PERSIST)
    private Set<Apartment> apartments;
}