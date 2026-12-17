package org.informatics.dao;

import org.informatics.data.Building;
import org.informatics.data.Company;
import org.informatics.data.Employee;
import org.informatics.dto.EmployeeBuildingCountDto;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import static org.informatics.config.SessionFactoryUtil.getSessionFactory;
import static org.junit.jupiter.api.Assertions.*;

class EmployeeDaoTest {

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

    private Employee persistEmployee(String firstName, String lastName, Company company) {
        Employee employee = Employee.builder()
                .firstName(firstName)
                .lastName(lastName)
                .hireDate(LocalDate.of(2020, 1, 1))
                .company(company)
                .build();

        getSessionFactory().inTransaction(session -> session.persist(employee));

        return employee;
    }

    private void persistBuilding(String address, Company company, Employee employee) {
        Building building = Building.builder()
                .address(address)
                .numberOfFloors((short) 5)
                .builtArea(new BigDecimal("500.00"))
                .commonArea(new BigDecimal("50.00"))
                .company(company)
                .employee(employee)
                .build();

        getSessionFactory().inTransaction(session -> session.persist(building));
    }

    @Test
    public void checkIfEmployeeIsSavedWhenCreated(){
        Company company = persistCompany("Microsoft");

        Employee employee = Employee.builder()
                .firstName("Ivan")
                .lastName("Ivanov")
                .hireDate(LocalDate.of(2020, 1, 1))
                .build();

        EmployeeDao.createEmployee(employee, company.getId());

        List<Employee> employees = EmployeeDao.getEmployeesByCompany(company.getId());

        assertEquals(1, employees.size());
        assertEquals(employee.getId(), employees.getFirst().getId());
        assertEquals("Ivan", employees.getFirst().getFirstName());
    }

    @Test
    public void checkIfExceptionIsThrownWhenCreatingEmployeeWithInvalidCompanyId(){
        Employee employee = Employee.builder()
                .firstName("Ivan")
                .lastName("Ivanov")
                .hireDate(LocalDate.of(2020, 1, 1))
                .build();

        assertThrows(IllegalArgumentException.class,
                () -> EmployeeDao.createEmployee(employee, 999));
    }

    @Test
    public void checkIfEmployeeIsReturnedWhenGettingExistingEmployee(){
        Company company = persistCompany("Microsoft");
        Employee employee = persistEmployee("Ivan", "Ivanov", company);

        Employee found = EmployeeDao.getEmployee(employee.getId());

        assertNotNull(found);
        assertEquals("Ivanov", found.getLastName());
    }

    @Test
    public void checkIfNullIsReturnedWhenGettingEmployeeWithInvalidId(){
        assertNull(EmployeeDao.getEmployee(999));
    }

    @Test
    public void checkIfAllEmployeesAreReturnedWhenGettingEmployees(){
        Company company = persistCompany("Microsoft");
        persistEmployee("Ivan", "Ivanov", company);
        persistEmployee("Petar", "Petrov", company);

        List<Employee> employees = EmployeeDao.getEmployees();

        assertEquals(2, employees.size());
    }

    @Test
    public void checkIfOnlyEmployeesOfCompanyAreReturnedWhenGettingByCompany(){
        Company company = persistCompany("Microsoft");
        Company anotherCompany = persistCompany("Google");
        persistEmployee("Ivan", "Ivanov", company);
        persistEmployee("Petar", "Petrov", company);
        persistEmployee("Georgi", "Georgiev", anotherCompany);

        List<Employee> employees = EmployeeDao.getEmployeesByCompany(company.getId());

        assertEquals(2, employees.size());
    }

    @Test
    public void checkIfEmployeesAreSortedByBuildingCountWhenGettingSortedByBuildingCount(){
        Company company = persistCompany("Microsoft");
        Employee withoutBuildings = persistEmployee("Ivan", "Ivanov", company);
        Employee withBuildings = persistEmployee("Petar", "Petrov", company);
        persistBuilding("Sofia", company, withBuildings);
        persistBuilding("Plovdiv", company, withBuildings);

        List<Employee> employees = EmployeeDao.getEmployeesSortedByBuildingCount();

        assertEquals(2, employees.size());
        assertEquals(withBuildings.getId(), employees.get(0).getId());
        assertEquals(withoutBuildings.getId(), employees.get(1).getId());
    }

    @Test
    public void checkIfEmployeesAreSortedByNameWhenGettingSortedByName(){
        Company company = persistCompany("Microsoft");
        persistEmployee("Petar", "Petrov", company);
        persistEmployee("Ivan", "Ivanov", company);

        List<Employee> employees = EmployeeDao.getEmployeesSortedByName();

        assertEquals("Ivan", employees.get(0).getFirstName());
        assertEquals("Petar", employees.get(1).getFirstName());
    }

    @Test
    public void checkIfEmployeeWithFewestBuildingsIsReturnedWhenGettingFewestBuildings(){
        Company company = persistCompany("Microsoft");
        Employee busy = persistEmployee("Ivan", "Ivanov", company);
        Employee free = persistEmployee("Petar", "Petrov", company);
        persistBuilding("Sofia", company, busy);

        Employee found = EmployeeDao.getEmployeeWithFewestBuildings(company.getId());

        assertEquals(free.getId(), found.getId());
    }

    @Test
    public void checkIfNullIsReturnedWhenGettingFewestBuildingsForCompanyWithoutEmployees(){
        Company company = persistCompany("Microsoft");

        assertNull(EmployeeDao.getEmployeeWithFewestBuildings(company.getId()));
    }

    @Test
    public void checkIfNewValuesAreSavedWhenEmployeeIsUpdated(){
        Company company = persistCompany("Microsoft");
        Employee employee = persistEmployee("Ivan", "Ivanov", company);

        Employee updated = Employee.builder()
                .firstName("Petar")
                .lastName("Petrov")
                .hireDate(LocalDate.of(2021, 5, 5))
                .build();

        EmployeeDao.updateEmployee(employee.getId(), updated);

        Employee found = EmployeeDao.getEmployee(employee.getId());

        assertEquals("Petar", found.getFirstName());
        assertEquals("Petrov", found.getLastName());
        assertEquals(LocalDate.of(2021, 5, 5), found.getHireDate());
    }

    @Test
    public void checkIfExceptionIsThrownWhenUpdatingEmployeeWithInvalidId(){
        Employee employee = Employee.builder()
                .firstName("Petar")
                .lastName("Petrov")
                .hireDate(LocalDate.of(2021, 5, 5))
                .build();

        assertThrows(IllegalArgumentException.class,
                () -> EmployeeDao.updateEmployee(999, employee));
    }

    @Test
    public void checkIfEmployeeIsRemovedWhenDeleted(){
        Company company = persistCompany("Microsoft");
        Employee employee = persistEmployee("Ivan", "Ivanov", company);

        EmployeeDao.deleteEmployee(employee.getId());

        assertNull(EmployeeDao.getEmployee(employee.getId()));
    }

    @Test
    public void checkIfExceptionIsThrownWhenDeletingEmployeeWithInvalidId(){
        assertThrows(IllegalArgumentException.class,
                () -> EmployeeDao.deleteEmployee(999));
    }

    @Test
    public void checkIfBuildingCountIsCorrectWhenGettingEmployeesWithBuildingCount(){
        Company company = persistCompany("Microsoft");
        Employee withoutBuildings = persistEmployee("Ivan", "Ivanov", company);
        Employee withBuildings = persistEmployee("Petar", "Petrov", company);
        persistBuilding("Sofia", company, withBuildings);
        persistBuilding("Plovdiv", company, withBuildings);

        List<EmployeeBuildingCountDto> employees =
                EmployeeDao.getEmployeesWithBuildingCount(company.getId());

        assertEquals(2, employees.size());
        assertEquals(withBuildings.getId(), employees.get(0).getEmployeeId());
        assertEquals(2, employees.get(0).getBuildingCount());
        assertEquals(withoutBuildings.getId(), employees.get(1).getEmployeeId());
        assertEquals(0, employees.get(1).getBuildingCount());
    }
}