package org.informatics.service;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import org.informatics.dao.CompanyDao;
import org.informatics.data.Company;

import java.util.List;
import java.util.stream.Collectors;

public class CompanyService {

    public static void createCompany(Company company) {
        try {
            CompanyDao.createCompany(company);
        } catch (ConstraintViolationException e) {
            throw new IllegalArgumentException(e.getConstraintViolations().stream()
                    .map(ConstraintViolation::getMessage).sorted().collect(Collectors.joining("; ")));
        }
    }

    public static Company getCompany(long id) {
        Company company = CompanyDao.getCompany(id);
        if (company == null) {
            throw new IllegalArgumentException("Company with id " + id + " not found!");
        }
        return company;
    }

    public static List<Company> getCompanies() {

        return CompanyDao.getCompanies();
    }

    public static void updateCompany(long id, Company company) {
        try {
            CompanyDao.updateCompany(id, company);
        } catch (ConstraintViolationException e) {
            throw new IllegalArgumentException(e.getConstraintViolations().stream()
                    .map(ConstraintViolation::getMessage).sorted().collect(Collectors.joining("; ")));
        }
    }

    public static void deleteCompany(long id) {

        CompanyDao.deleteCompany(id);
    }
}