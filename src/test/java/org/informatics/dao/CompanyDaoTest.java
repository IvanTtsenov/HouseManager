package org.informatics.dao;

import org.informatics.data.Company;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.informatics.config.SessionFactoryUtil.getSessionFactory;
import static org.junit.jupiter.api.Assertions.*;

class CompanyDaoTest {

    @BeforeEach
    void initTests(){
        getSessionFactory().getSchemaManager().truncateMappedObjects();
    }

    @AfterEach
    void endTests(){
        getSessionFactory().getSchemaManager().truncateMappedObjects();
    }

    @Test
    public void checkIfCompanyFollowsValidationConstraintsWhenCreated(){
        Company company = Company.builder()
                .name("Microsoft")
                .build();

        CompanyDao.createCompany(company);
        List<Company> companies = CompanyDao.getCompanies();
        assertEquals(1,companies.getFirst().getId());
        assertEquals("Microsoft", companies.getFirst().getName());
    }

    @Test
    void getCompany() {
    }

    @Test
    void getCompanies() {
    }

    @Test
    void updateCompany() {
    }

    @Test
    void deleteCompany() {
    }
}