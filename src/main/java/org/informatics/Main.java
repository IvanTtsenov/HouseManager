package org.informatics;

import org.hibernate.Session;
import org.informatics.config.SessionFactoryUtil;
import org.informatics.dao.BuildingDao;
import org.informatics.dao.CompanyDao;
import org.informatics.dao.EmployeeDao;
import org.informatics.data.Building;
import org.informatics.data.Company;
import org.informatics.data.Employee;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {

        //Companies
        Company company = new Company();
        company.setName("Microsoft");
        CompanyDao.createCompany(company);
        CompanyDao.getCompany(1);

        //Employees
        Employee employee = new Employee();
        employee.setFirstName("Ivan");
        employee.setLastName("Tsenov");
        employee.setHireDate(LocalDate.of(2000, 5, 11));
        EmployeeDao.createEmployee(employee, company.getId());
        EmployeeDao.getEmployee(1);

        //Buildings
        Building building = new Building();
        building.setAddress("Boris III,56 boulevard");
        building.setNumberOfFloors((short) 6);
        building.setBuiltArea(new BigDecimal("850.50"));
        building.setCommonArea(new BigDecimal("120.00"));

        //Get employee with the least amount of buildings and assign new building to him
        Employee assigned = EmployeeDao.getEmployeeWithFewestBuildings(company.getId());
        BuildingDao.createBuilding(building, company.getId(), assigned.getId());

    }
}