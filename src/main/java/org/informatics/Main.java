package org.informatics;

import org.informatics.dao.ApartmentDao;
import org.informatics.dao.BuildingDao;
import org.informatics.dao.CompanyDao;
import org.informatics.dao.EmployeeDao;
import org.informatics.data.Apartment;
import org.informatics.data.Building;
import org.informatics.data.Company;
import org.informatics.data.Employee;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {

        //Companies
        Company company = new Company();
        company.setName("Netflix");
        CompanyDao.createCompany(company);

        //Employees
        Employee employee = new Employee();
        employee.setFirstName("Pesho");
        employee.setLastName("Peshov");
        employee.setHireDate(LocalDate.of(2008, 1, 16));
        EmployeeDao.createEmployee(employee, company.getId());

        //Buildings
        Building building = new Building();
        building.setAddress("Patriarh Evtimii 5");
        building.setNumberOfFloors((short) 6);
        building.setBuiltArea(new BigDecimal("900"));
        building.setCommonArea(new BigDecimal("100"));

        //Get employee with the least amount of buildings and assign new building to him
        Employee assigned = EmployeeDao.getEmployeeWithFewestBuildings(company.getId());
        BuildingDao.createBuilding(building, company.getId(), assigned.getId());

        //Apartments
        Apartment apartment = new Apartment();
        apartment.setFloor((short) 5);
        apartment.setApartmentNumber((short) 5);
        apartment.setApartmentSize(new BigDecimal("75.50"));
        apartment.setPets(3);

        ApartmentDao.createApartment(apartment, building.getId());
    }
}