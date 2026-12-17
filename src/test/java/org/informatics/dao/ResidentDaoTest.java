package org.informatics.dao;

import org.informatics.data.Apartment;
import org.informatics.data.Building;
import org.informatics.data.Company;
import org.informatics.data.Employee;
import org.informatics.data.Resident;
import org.informatics.dto.ResidentDto;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.List;

import static org.informatics.config.SessionFactoryUtil.getSessionFactory;
import static org.junit.jupiter.api.Assertions.*;

class ResidentDaoTest {

    @BeforeEach
    void initTests(){
        getSessionFactory().getSchemaManager().truncateMappedObjects();
    }

    @AfterEach
    void endTests(){
        getSessionFactory().getSchemaManager().truncateMappedObjects();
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

    private Resident persistResident(String firstName, String lastName, LocalDate birthDate, Apartment apartment) {
        Resident resident = Resident.builder()
                .firstName(firstName)
                .lastName(lastName)
                .birthDate(birthDate)
                .useElevator(false)
                .apartment(apartment)
                .build();

        getSessionFactory().inTransaction(session -> session.persist(resident));

        return resident;
    }

    @Test
    public void checkIfResidentIsSavedWhenCreated(){
        Apartment apartment = persistApartment(persistBuilding("Sofia"), (short) 1);

        Resident resident = Resident.builder()
                .firstName("Ivan")
                .lastName("Ivanov")
                .birthDate(LocalDate.of(1990, 4, 20))
                .useElevator(true)
                .build();

        ResidentDao.createResident(resident, apartment.getId());

        List<Resident> residents = ResidentDao.getResidentsByApartment(apartment.getId());

        assertEquals(1, residents.size());
        assertEquals(resident.getId(), residents.getFirst().getId());
        assertEquals("Ivan", residents.getFirst().getFirstName());
    }

    @Test
    public void checkIfExceptionIsThrownWhenCreatingResidentWithInvalidApartmentId(){
        Resident resident = Resident.builder()
                .firstName("Ivan")
                .lastName("Ivanov")
                .birthDate(LocalDate.of(1990, 4, 20))
                .useElevator(true)
                .build();

        assertThrows(IllegalArgumentException.class,
                () -> ResidentDao.createResident(resident, 999));
    }

    @Test
    public void checkIfResidentIsReturnedWhenGettingExistingResident(){
        Apartment apartment = persistApartment(persistBuilding("Sofia"), (short) 1);
        Resident resident = persistResident("Ivan", "Ivanov", LocalDate.of(1990, 4, 20), apartment);

        Resident found = ResidentDao.getResident(resident.getId());

        assertNotNull(found);
        assertEquals("Ivanov", found.getLastName());
    }

    @Test
    public void checkIfNullIsReturnedWhenGettingResidentWithInvalidId(){
        assertNull(ResidentDao.getResident(999));
    }

    @Test
    public void checkIfAllResidentsAreReturnedWhenGettingResidents(){
        Apartment apartment = persistApartment(persistBuilding("Sofia"), (short) 1);
        persistResident("Ivan", "Ivanov", LocalDate.of(1990, 4, 20), apartment);
        persistResident("Petar", "Petrov", LocalDate.of(1985, 1, 5), apartment);

        List<Resident> residents = ResidentDao.getResidents();

        assertEquals(2, residents.size());
    }

    @Test
    public void checkIfResidentsAreSortedByNameWhenGettingSortedByName(){
        Apartment apartment = persistApartment(persistBuilding("Sofia"), (short) 1);
        persistResident("Petar", "Petrov", LocalDate.of(1985, 1, 5), apartment);
        persistResident("Ivan", "Ivanov", LocalDate.of(1990, 4, 20), apartment);

        List<Resident> residents = ResidentDao.getResidentsSortedByName();

        assertEquals("Ivan", residents.get(0).getFirstName());
        assertEquals("Petar", residents.get(1).getFirstName());
    }

    @Test
    public void checkIfYoungestResidentIsFirstWhenGettingSortedByAge(){
        Apartment apartment = persistApartment(persistBuilding("Sofia"), (short) 1);
        persistResident("Petar", "Petrov", LocalDate.of(1960, 1, 5), apartment);
        persistResident("Ivan", "Ivanov", LocalDate.of(2000, 4, 20), apartment);

        List<Resident> residents = ResidentDao.getResidentsSortedByAge();

        assertEquals("Ivan", residents.get(0).getFirstName());
        assertEquals("Petar", residents.get(1).getFirstName());
    }

    @Test
    public void checkIfOnlyResidentsOfApartmentAreReturnedWhenGettingByApartment(){
        Building building = persistBuilding("Sofia");
        Apartment apartment = persistApartment(building, (short) 1);
        Apartment anotherApartment = persistApartment(building, (short) 2);
        persistResident("Ivan", "Ivanov", LocalDate.of(1990, 4, 20), apartment);
        persistResident("Petar", "Petrov", LocalDate.of(1985, 1, 5), anotherApartment);

        List<Resident> residents = ResidentDao.getResidentsByApartment(apartment.getId());

        assertEquals(1, residents.size());
        assertEquals("Ivan", residents.getFirst().getFirstName());
    }

    @Test
    public void checkIfOnlyResidentsOfBuildingAreReturnedWhenGettingByBuilding(){
        Building building = persistBuilding("Sofia");
        Building anotherBuilding = persistBuilding("Plovdiv");
        Apartment apartment = persistApartment(building, (short) 1);
        Apartment anotherApartment = persistApartment(anotherBuilding, (short) 1);
        persistResident("Ivan", "Ivanov", LocalDate.of(1990, 4, 20), apartment);
        persistResident("Petar", "Petrov", LocalDate.of(1985, 1, 5), anotherApartment);

        List<Resident> residents = ResidentDao.getResidentsByBuilding(building.getId());

        assertEquals(1, residents.size());
        assertEquals("Ivan", residents.getFirst().getFirstName());
    }

    @Test
    public void checkIfCorrectCountIsReturnedWhenCountingResidentsByBuilding(){
        Building building = persistBuilding("Sofia");
        Building anotherBuilding = persistBuilding("Plovdiv");
        Apartment apartment = persistApartment(building, (short) 1);
        Apartment anotherApartment = persistApartment(anotherBuilding, (short) 1);
        persistResident("Ivan", "Ivanov", LocalDate.of(1990, 4, 20), apartment);
        persistResident("Petar", "Petrov", LocalDate.of(1985, 1, 5), apartment);
        persistResident("Georgi", "Georgiev", LocalDate.of(1970, 3, 3), anotherApartment);

        assertEquals(2, ResidentDao.countResidentsByBuilding(building.getId()));
    }

    @Test
    public void checkIfNewValuesAreSavedWhenResidentIsUpdated(){
        Apartment apartment = persistApartment(persistBuilding("Sofia"), (short) 1);
        Resident resident = persistResident("Ivan", "Ivanov", LocalDate.of(1990, 4, 20), apartment);

        Resident updated = Resident.builder()
                .firstName("Petar")
                .lastName("Petrov")
                .birthDate(LocalDate.of(1985, 1, 5))
                .useElevator(true)
                .build();

        ResidentDao.updateResident(resident.getId(), updated);

        Resident found = ResidentDao.getResident(resident.getId());

        assertEquals("Petar", found.getFirstName());
        assertEquals("Petrov", found.getLastName());
        assertEquals(LocalDate.of(1985, 1, 5), found.getBirthDate());
        assertTrue(found.isUseElevator());
    }

    @Test
    public void checkIfExceptionIsThrownWhenUpdatingResidentWithInvalidId(){
        Resident resident = Resident.builder()
                .firstName("Petar")
                .lastName("Petrov")
                .birthDate(LocalDate.of(1985, 1, 5))
                .useElevator(true)
                .build();

        assertThrows(IllegalArgumentException.class,
                () -> ResidentDao.updateResident(999, resident));
    }

    @Test
    public void checkIfResidentIsRemovedWhenDeleted(){
        Apartment apartment = persistApartment(persistBuilding("Sofia"), (short) 1);
        Resident resident = persistResident("Ivan", "Ivanov", LocalDate.of(1990, 4, 20), apartment);

        ResidentDao.deleteResident(resident.getId());

        assertNull(ResidentDao.getResident(resident.getId()));
    }

    @Test
    public void checkIfExceptionIsThrownWhenDeletingResidentWithInvalidId(){
        assertThrows(IllegalArgumentException.class,
                () -> ResidentDao.deleteResident(999));
    }

    @Test
    public void checkIfResidentDtosAreSortedByNameWhenGettingByBuildingSortedByName(){
        Building building = persistBuilding("Sofia");
        Apartment apartment = persistApartment(building, (short) 7);
        persistResident("Petar", "Petrov", LocalDate.of(1985, 1, 5), apartment);
        persistResident("Ivan", "Ivanov", LocalDate.of(1990, 4, 20), apartment);

        List<ResidentDto> residents = ResidentDao.getResidentDtosByBuildingSortedByName(building.getId());

        assertEquals(2, residents.size());
        assertEquals("Ivan", residents.get(0).getFirstName());
        assertEquals(7, residents.get(0).getApartmentNumber());
        assertEquals("Sofia", residents.get(0).getBuildingAddress());
        assertEquals("Petar", residents.get(1).getFirstName());
    }

    @Test
    public void checkIfYoungestResidentDtoIsFirstWhenGettingByBuildingSortedByAge(){
        Building building = persistBuilding("Sofia");
        Apartment apartment = persistApartment(building, (short) 7);
        persistResident("Petar", "Petrov", LocalDate.of(1960, 1, 5), apartment);
        persistResident("Ivan", "Ivanov", LocalDate.of(2000, 4, 20), apartment);

        List<ResidentDto> residents = ResidentDao.getResidentDtosByBuildingSortedByAge(building.getId());

        assertEquals(2, residents.size());
        assertEquals("Ivan", residents.get(0).getFirstName());
        assertEquals("Petar", residents.get(1).getFirstName());
    }
}