package org.informatics.data;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.HashSet;
import java.util.Set;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "owner")
@AttributeOverride(name = "id", column = @Column(name = "owner_id"))
@Getter
@Setter
public class Owner extends BaseEntity {

    @Column(name = "first_name", nullable = false, length = 45)
    private String firstName;

    @Column(name = "last_name", nullable = false, length = 45)
    private String lastName;

    @ManyToMany(mappedBy = "owners", fetch = FetchType.LAZY, cascade = CascadeType.PERSIST)
    private Set<Apartment> apartments;
}
