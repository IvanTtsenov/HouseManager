package org.informatics.dao;

import jakarta.validation.ConstraintViolationException;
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

    private Company persistCompany(String name) {
        Company company = Company.builder()
                .name(name)
                .build();

        getSessionFactory().inTransaction(session -> session.persist(company));

        return company;
    }

    @Test
    public void checkIfCompanyIsSavedWhenCreated(){
        Company company = Company.builder()
                .name("Microsoft")
                .build();

        CompanyDao.createCompany(company);

        List<Company> companies = CompanyDao.getCompanies();

        assertEquals(1, companies.size());
        assertEquals(company.getId(), companies.getFirst().getId());
        assertEquals("Microsoft", companies.getFirst().getName());
    }

    @Test
    public void checkIfCompanyFollowsValidationConstraintsWhenCreated(){
        Company company = Company.builder()
                .name("")
                .build();

        assertThrows(ConstraintViolationException.class,
                () -> CompanyDao.createCompany(company));
    }

    @Test
    public void checkIfCompanyIsReturnedWhenGettingExistingCompany(){
        Company company = persistCompany("Microsoft");

        Company found = CompanyDao.getCompany(company.getId());

        assertNotNull(found);
        assertEquals("Microsoft", found.getName());
    }

    @Test
    public void checkIfNullIsReturnedWhenGettingCompanyWithInvalidId(){
        assertNull(CompanyDao.getCompany(999));
    }

    @Test
    public void checkIfAllCompaniesAreReturnedWhenGettingCompanies(){
        persistCompany("Microsoft");
        persistCompany("Google");

        List<Company> companies = CompanyDao.getCompanies();

        assertEquals(2, companies.size());
    }

    @Test
    public void checkIfEmptyListIsReturnedWhenThereAreNoCompanies(){
        assertTrue(CompanyDao.getCompanies().isEmpty());
    }

    @Test
    public void checkIfNewNameIsSavedWhenCompanyIsUpdated(){
        Company company = persistCompany("Microsoft");

        Company updated = Company.builder()
                .name("Google")
                .build();

        CompanyDao.updateCompany(company.getId(), updated);

        assertEquals("Google", CompanyDao.getCompany(company.getId()).getName());
    }

    @Test
    public void checkIfExceptionIsThrownWhenUpdatingCompanyWithInvalidId(){
        Company company = Company.builder()
                .name("Google")
                .build();

        assertThrows(IllegalArgumentException.class,
                () -> CompanyDao.updateCompany(999, company));
    }

    @Test
    public void checkIfCompanyIsRemovedWhenDeleted(){
        Company company = persistCompany("Microsoft");

        CompanyDao.deleteCompany(company.getId());

        assertNull(CompanyDao.getCompany(company.getId()));
    }

    @Test
    public void checkIfExceptionIsThrownWhenDeletingCompanyWithInvalidId(){
        assertThrows(IllegalArgumentException.class,
                () -> CompanyDao.deleteCompany(999));
    }
}