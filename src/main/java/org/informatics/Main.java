package org.informatics;

import org.hibernate.Session;
import org.informatics.config.SessionFactoryUtil;
import org.informatics.dao.CompanyDao;
import org.informatics.dao.EmployeeDao;
import org.informatics.data.Company;
import org.informatics.data.Employee;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        Company company = new Company();
        company.setName("SAP");

        CompanyDao.createCompany(company);
        CompanyDao.getCompany(1);


        Employee employee = new Employee();
        employee.setFirstName("Yoan");
        employee.setLastName("Petrov");
        employee.setHireDate(LocalDate.of(2000, 5, 11));

        EmployeeDao.createEmployee(employee, company.getId());
        EmployeeDao.getEmployee(1);
    }
}