package org.informatics.dao;

import org.informatics.data.Building;
import org.informatics.data.Company;
import org.informatics.data.Employee;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import static org.informatics.config.SessionFactoryUtil.getSessionFactory;
import static org.junit.jupiter.api.Assertions.*;

class BuildingDaoTest {

    @BeforeEach
    void initTests(){
        getSessionFactory().getSchemaManager().truncateMappedObjects();
    }

    @AfterEach
    void endTests(){
        getSessionFactory().getSchemaManager().truncateMappedObjects();
    }

    private Company persistCompany(String name) {
        Company company = Company.builder()
                .name(name)
                .build();

        getSessionFactory().inTransaction(session -> session.persist(company));

        return company;
    }

    private Employee persistEmployee(String firstName, Company company) {
        Employee employee = Employee.builder()
                .firstName(firstName)
                .lastName("Ivanov")
                .hireDate(LocalDate.of(2020, 1, 1))
                .company(company)
                .build();

        getSessionFactory().inTransaction(session -> session.persist(employee));

        return employee;
    }

    private Building persistBuilding(String address, Company company, Employee employee) {
        Building building = Building.builder()
                .address(address)
                .numberOfFloors((short) 5)
                .builtArea(new BigDecimal("500.00"))
                .commonArea(new BigDecimal("50.00"))
                .company(company)
                .employee(employee)
                .build();

        getSessionFactory().inTransaction(session -> session.persist(building));

        return building;
    }

    @Test
    public void checkIfBuildingIsSavedWhenCreated(){
        Company company = persistCompany("Microsoft");
        Employee employee = persistEmployee("Ivan", company);

        Building building = Building.builder()
                .address("Sofia")
                .numberOfFloors((short) 5)
                .builtArea(new BigDecimal("500.00"))
                .commonArea(new BigDecimal("50.00"))
                .build();

        BuildingDao.createBuilding(building, company.getId(), employee.getId());

        List<Building> buildings = BuildingDao.getBuildingsByEmployee(employee.getId());

        assertEquals(1, buildings.size());
        assertEquals(building.getId(), buildings.getFirst().getId());
        assertEquals("Sofia", buildings.getFirst().getAddress());
    }

    @Test
    public void checkIfExceptionIsThrownWhenCreatingBuildingWithEmployeeFromAnotherCompany(){
        Company company = persistCompany("Microsoft");
        Company anotherCompany = persistCompany("Google");
        Employee employee = persistEmployee("Ivan", anotherCompany);

        Building building = Building.builder()
                .address("Sofia")
                .numberOfFloors((short) 5)
                .builtArea(new BigDecimal("500.00"))
                .commonArea(new BigDecimal("50.00"))
                .build();

        assertThrows(IllegalArgumentException.class,
                () -> BuildingDao.createBuilding(building, company.getId(), employee.getId()));
    }

    @Test
    public void checkIfBuildingIsReturnedWhenGettingExistingBuilding(){
        Company company = persistCompany("Microsoft");
        Employee employee = persistEmployee("Ivan", company);
        Building building = persistBuilding("Sofia", company, employee);

        Building found = BuildingDao.getBuilding(building.getId());

        assertNotNull(found);
        assertEquals("Sofia", found.getAddress());
    }

    @Test
    public void checkIfNullIsReturnedWhenGettingBuildingWithInvalidId(){
        assertNull(BuildingDao.getBuilding(999));
    }

    @Test
    public void checkIfAllBuildingsAreReturnedWhenGettingBuildings(){
        Company company = persistCompany("Microsoft");
        Employee employee = persistEmployee("Ivan", company);
        persistBuilding("Sofia", company, employee);
        persistBuilding("Plovdiv", company, employee);

        List<Building> buildings = BuildingDao.getBuildings();

        assertEquals(2, buildings.size());
    }

    @Test
    public void checkIfOnlyBuildingsOfCompanyAreReturnedWhenGettingByCompany(){
        Company company = persistCompany("Microsoft");
        Company anotherCompany = persistCompany("Google");
        Employee employee = persistEmployee("Ivan", company);
        Employee anotherEmployee = persistEmployee("Petar", anotherCompany);
        persistBuilding("Sofia", company, employee);
        persistBuilding("Plovdiv", anotherCompany, anotherEmployee);

        List<Building> buildings = BuildingDao.getBuildingsByCompany(company.getId());

        assertEquals(1, buildings.size());
        assertEquals("Sofia", buildings.getFirst().getAddress());
    }

    @Test
    public void checkIfOnlyBuildingsOfEmployeeAreReturnedWhenGettingByEmployee(){
        Company company = persistCompany("Microsoft");
        Employee employee = persistEmployee("Ivan", company);
        Employee anotherEmployee = persistEmployee("Petar", company);
        persistBuilding("Sofia", company, employee);
        persistBuilding("Plovdiv", company, anotherEmployee);

        List<Building> buildings = BuildingDao.getBuildingsByEmployee(employee.getId());

        assertEquals(1, buildings.size());
        assertEquals("Sofia", buildings.getFirst().getAddress());
    }

    @Test
    public void checkIfCorrectCountIsReturnedWhenCountingBuildingsByEmployee(){
        Company company = persistCompany("Microsoft");
        Employee employee = persistEmployee("Ivan", company);
        Employee anotherEmployee = persistEmployee("Petar", company);
        persistBuilding("Sofia", company, employee);
        persistBuilding("Plovdiv", company, employee);
        persistBuilding("Varna", company, anotherEmployee);

        assertEquals(2, BuildingDao.countBuildingsByEmployee(employee.getId()));
    }

    @Test
    public void checkIfCorrectCountIsReturnedWhenCountingBuildingsByCompany(){
        Company company = persistCompany("Microsoft");
        Company anotherCompany = persistCompany("Google");
        Employee employee = persistEmployee("Ivan", company);
        Employee anotherEmployee = persistEmployee("Petar", anotherCompany);
        persistBuilding("Sofia", company, employee);
        persistBuilding("Plovdiv", company, employee);
        persistBuilding("Varna", anotherCompany, anotherEmployee);

        assertEquals(2, BuildingDao.countBuildingsByCompany(company.getId()));
    }

    @Test
    public void checkIfNewValuesAreSavedWhenBuildingIsUpdated(){
        Company company = persistCompany("Microsoft");
        Employee employee = persistEmployee("Ivan", company);
        Building building = persistBuilding("Sofia", company, employee);

        Building updated = Building.builder()
                .address("Plovdiv")
                .numberOfFloors((short) 8)
                .builtArea(new BigDecimal("900.00"))
                .commonArea(new BigDecimal("90.00"))
                .build();

        BuildingDao.updateBuilding(building.getId(), updated);

        Building found = BuildingDao.getBuilding(building.getId());

        assertEquals("Plovdiv", found.getAddress());
        assertEquals(8, found.getNumberOfFloors());
        assertEquals(new BigDecimal("900.00"), found.getBuiltArea());
        assertEquals(new BigDecimal("90.00"), found.getCommonArea());
    }

    @Test
    public void checkIfExceptionIsThrownWhenUpdatingBuildingWithInvalidId(){
        Building building = Building.builder()
                .address("Plovdiv")
                .numberOfFloors((short) 8)
                .builtArea(new BigDecimal("900.00"))
                .commonArea(new BigDecimal("90.00"))
                .build();

        assertThrows(IllegalArgumentException.class,
                () -> BuildingDao.updateBuilding(999, building));
    }

    @Test
    public void checkIfEmployeeIsChangedWhenUpdatingBuildingEmployee(){
        Company company = persistCompany("Microsoft");
        Employee oldEmployee = persistEmployee("Ivan", company);
        Employee newEmployee = persistEmployee("Petar", company);
        Building building = persistBuilding("Sofia", company, oldEmployee);

        BuildingDao.updateBuildingEmployee(building.getId(), newEmployee.getId());

        assertEquals(0, BuildingDao.countBuildingsByEmployee(oldEmployee.getId()));
        assertEquals(1, BuildingDao.countBuildingsByEmployee(newEmployee.getId()));
    }

    @Test
    public void checkIfExceptionIsThrownWhenUpdatingBuildingEmployeeWithEmployeeFromAnotherCompany(){
        Company company = persistCompany("Microsoft");
        Company anotherCompany = persistCompany("Google");
        Employee employee = persistEmployee("Ivan", company);
        Employee foreignEmployee = persistEmployee("Petar", anotherCompany);
        Building building = persistBuilding("Sofia", company, employee);

        assertThrows(IllegalArgumentException.class,
                () -> BuildingDao.updateBuildingEmployee(building.getId(), foreignEmployee.getId()));
    }

    @Test
    public void checkIfBuildingIsRemovedWhenDeleted(){
        Company company = persistCompany("Microsoft");
        Employee employee = persistEmployee("Ivan", company);
        Building building = persistBuilding("Sofia", company, employee);

        BuildingDao.deleteBuilding(building.getId());

        assertNull(BuildingDao.getBuilding(building.getId()));
    }

    @Test
    public void checkIfExceptionIsThrownWhenDeletingBuildingWithInvalidId(){
        assertThrows(IllegalArgumentException.class,
                () -> BuildingDao.deleteBuilding(999));
    }
}