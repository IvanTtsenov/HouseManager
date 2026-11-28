package org.informatics;

import org.hibernate.Session;
import org.informatics.config.SessionFactoryUtil;
import org.informatics.dao.CompanyDao;
import org.informatics.data.Company;

public class Main {
    public static void main(String[] args) {
        Company company = new Company();
        company.setName("ExampleCompany");

        CompanyDao.createCompany(company);

        CompanyDao.getCompany(1);
    }
}