package org.informatics.dao;

import org.informatics.config.SessionFactoryUtil;
import org.informatics.data.Company;

import java.util.List;


public class CompanyDao {

    public static void createCompany(Company company) {
        SessionFactoryUtil.getSessionFactory().inTransaction(session -> session.persist(company));
    }

    public static Company getCompany(long id) {
        return SessionFactoryUtil.getSessionFactory().fromSession(session -> session.find(Company.class, id));
    }

    public static List<Company> getCompanies() {
        return SessionFactoryUtil.getSessionFactory().fromSession(session ->
                session.createQuery("SELECT c FROM Company c", Company.class)
                        .getResultList());
    }

    public static void updateCompany(long id, Company company) {
        SessionFactoryUtil.getSessionFactory().inTransaction(session -> {
            Company existing = session.find(Company.class, id);
            if (existing == null) {
                throw new IllegalArgumentException("Company with id " + id + " not found");
            }
            existing.setName(company.getName());
        });
    }

    public static void deleteCompany(long id) {
        SessionFactoryUtil.getSessionFactory().inTransaction(session -> {
            Company existing = session.find(Company.class, id);
            if (existing == null) {
                throw new IllegalArgumentException("Company with id " + id + " not found");
            }
            session.remove(existing);
        });
    }
}
