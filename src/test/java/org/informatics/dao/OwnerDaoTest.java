package org.informatics.dao;

import jakarta.validation.ConstraintViolationException;
import org.informatics.data.Apartment;
import org.informatics.data.Building;
import org.informatics.data.Company;
import org.informatics.data.Employee;
import org.informatics.data.Owner;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.List;

import static org.informatics.config.SessionFactoryUtil.getSessionFactory;
import static org.junit.jupiter.api.Assertions.*;

class OwnerDaoTest {

    @BeforeEach
    void initTests(){
        getSessionFactory().getSchemaManager().truncateMappedObjects();
    }

    @AfterEach
    void endTests(){
        getSessionFactory().getSchemaManager().truncateMappedObjects();
    }

    private Owner persistOwner(String firstName, String lastName) {
        Owner owner = Owner.builder()
                .firstName(firstName)
                .lastName(lastName)
                .build();

        getSessionFactory().inTransaction(session -> session.persist(owner));

        return owner;
    }

    private Building persistBuilding(String address) {
        Company company = Company.builder()
                .name("Test Company")
                .build();

        Employee employee = Employee.builder()
                .firstName("Ivan")
                .lastName("Ivanov")
                .hireDate(LocalDate.of(2020, 1, 1))
                .company(company)
                .build();

        Building building = Building.builder()
                .address(address)
                .numberOfFloors((short) 5)
                .builtArea(new BigDecimal("500.00"))
                .commonArea(new BigDecimal("50.00"))
                .company(company)
                .employee(employee)
                .build();

        getSessionFactory().inTransaction(session -> {
            session.persist(company);
            session.persist(employee);
            session.persist(building);
        });

        return building;
    }

    private Apartment persistApartment(Building building, short number) {
        Apartment apartment = Apartment.builder()
                .floor((short) 1)
                .apartmentNumber(number)
                .apartmentSize(new BigDecimal("80.00"))
                .pets(0)
                .owners(new HashSet<>())
                .building(building)
                .build();

        getSessionFactory().inTransaction(session -> session.persist(apartment));

        return apartment;
    }

    @Test
    public void checkIfOwnerIsSavedWhenCreated(){
        Owner owner = Owner.builder()
                .firstName("Ivan")
                .lastName("Ivanov")
                .build();

        OwnerDao.createOwner(owner);

        List<Owner> owners = OwnerDao.getOwners();

        assertEquals(1, owners.size());
        assertEquals(owner.getId(), owners.getFirst().getId());
        assertEquals("Ivan", owners.getFirst().getFirstName());
    }

    @Test
    public void checkIfOwnerFollowsValidationConstraintsWhenCreated(){
        Owner owner = Owner.builder()
                .firstName("")
                .lastName("Ivanov")
                .build();

        assertThrows(ConstraintViolationException.class,
                () -> OwnerDao.createOwner(owner));
    }

    @Test
    public void checkIfOwnerIsReturnedWhenGettingExistingOwner(){
        Owner owner = persistOwner("Ivan", "Ivanov");

        Owner found = OwnerDao.getOwner(owner.getId());

        assertNotNull(found);
        assertEquals("Ivanov", found.getLastName());
    }

    @Test
    public void checkIfNullIsReturnedWhenGettingOwnerWithInvalidId(){
        assertNull(OwnerDao.getOwner(999));
    }

    @Test
    public void checkIfAllOwnersAreReturnedWhenGettingOwners(){
        persistOwner("Ivan", "Ivanov");
        persistOwner("Petar", "Petrov");

        List<Owner> owners = OwnerDao.getOwners();

        assertEquals(2, owners.size());
    }

    @Test
    public void checkIfOnlyOwnersOfApartmentAreReturnedWhenGettingByApartment(){
        Building building = persistBuilding("Sofia");
        Apartment apartment = persistApartment(building, (short) 1);
        Apartment anotherApartment = persistApartment(building, (short) 2);
        Owner owner = persistOwner("Ivan", "Ivanov");
        Owner anotherOwner = persistOwner("Petar", "Petrov");

        ApartmentDao.addOwner(apartment.getId(), owner.getId());
        ApartmentDao.addOwner(anotherApartment.getId(), anotherOwner.getId());

        List<Owner> owners = OwnerDao.getOwnersByApartment(apartment.getId());

        assertEquals(1, owners.size());
        assertEquals("Ivan", owners.getFirst().getFirstName());
    }

    @Test
    public void checkIfOwnersAreSortedByNameWhenGettingSortedByName(){
        persistOwner("Petar", "Petrov");
        persistOwner("Ivan", "Ivanov");

        List<Owner> owners = OwnerDao.getOwnersSortedByName();

        assertEquals("Ivan", owners.get(0).getFirstName());
        assertEquals("Petar", owners.get(1).getFirstName());
    }

    @Test
    public void checkIfNewValuesAreSavedWhenOwnerIsUpdated(){
        Owner owner = persistOwner("Ivan", "Ivanov");

        Owner updated = Owner.builder()
                .firstName("Petar")
                .lastName("Petrov")
                .build();

        OwnerDao.updateOwner(owner.getId(), updated);

        Owner found = OwnerDao.getOwner(owner.getId());

        assertEquals("Petar", found.getFirstName());
        assertEquals("Petrov", found.getLastName());
    }

    @Test
    public void checkIfExceptionIsThrownWhenUpdatingOwnerWithInvalidId(){
        Owner owner = Owner.builder()
                .firstName("Petar")
                .lastName("Petrov")
                .build();

        assertThrows(IllegalArgumentException.class,
                () -> OwnerDao.updateOwner(999, owner));
    }

    @Test
    public void checkIfOwnerIsRemovedButApartmentIsKeptWhenDeleted(){
        Apartment apartment = persistApartment(persistBuilding("Sofia"), (short) 1);
        Owner owner = persistOwner("Ivan", "Ivanov");
        ApartmentDao.addOwner(apartment.getId(), owner.getId());

        OwnerDao.deleteOwner(owner.getId());

        assertNull(OwnerDao.getOwner(owner.getId()));
        assertNotNull(ApartmentDao.getApartment(apartment.getId()));
        assertTrue(OwnerDao.getOwnersByApartment(apartment.getId()).isEmpty());
    }

    @Test
    public void checkIfExceptionIsThrownWhenDeletingOwnerWithInvalidId(){
        assertThrows(IllegalArgumentException.class,
                () -> OwnerDao.deleteOwner(999));
    }
}