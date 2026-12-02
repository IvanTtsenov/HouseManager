package org.informatics;

import org.informatics.dao.*;
import org.informatics.data.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.HashSet;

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

        //Owners
        Owner owner = new Owner();
        owner.setFirstName("Petar");
        owner.setLastName("Dimitrov");

        OwnerDao.createOwner(owner);

        // link the owner to the apartment
        ApartmentDao.addOwner(apartment.getId(), owner.getId());

        //Residents
        Resident resident = new Resident();
        resident.setFirstName("Pesho");
        resident.setLastName("Peshov");
        resident.setBirthDate(LocalDate.of(1990, 4, 20));
        resident.setUseElevator(true);

        ResidentDao.createResident(resident, apartment.getId());

        //Fees
        Fees fee = new Fees();
        fee.setPricePerArea(new BigDecimal("1.20"));
        fee.setElevatorFee(new BigDecimal("5.00"));
        fee.setPetFee(new BigDecimal("3.00"));
        fee.setFromDate(LocalDate.of(2020, 1, 1));

        FeesDao.createFees(fee, building.getId());
    }
}