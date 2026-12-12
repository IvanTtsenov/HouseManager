package org.informatics.dao;

import org.informatics.config.SessionFactoryUtil;
import org.informatics.data.Company;
import org.informatics.data.Employee;
import org.informatics.dto.EmployeeBuildingCountDto;

import java.util.List;


public class EmployeeDao {

    public static void createEmployee(Employee employee, long companyId) {
        SessionFactoryUtil.getSessionFactory().inTransaction(session -> {
            if (session.find(Company.class, companyId) == null) {
                throw new IllegalArgumentException("Company with id " + companyId + " not found");
            }
            employee.setCompany(session.getReference(Company.class, companyId));
            session.persist(employee);
        });
    }

    public static Employee getEmployee(long id) {
        return SessionFactoryUtil.getSessionFactory().fromSession(session -> session.find(Employee.class, id));
    }

    public static List<Employee> getEmployees() {
        return SessionFactoryUtil.getSessionFactory().fromSession(session ->
                session.createQuery("SELECT e FROM Employee e", Employee.class)
                        .getResultList());
    }

    public static List<Employee> getEmployeesByCompany(long companyId) {
        return SessionFactoryUtil.getSessionFactory().fromSession(session ->
                session.createQuery("SELECT e FROM Employee e WHERE e.company.id = :companyId", Employee.class)
                        .setParameter("companyId", companyId)
                        .getResultList());
    }

    public static List<Employee> getEmployeesSortedByBuildingCount() {
        return SessionFactoryUtil.getSessionFactory().fromSession(session ->
                session.createQuery("SELECT e FROM Employee e ORDER BY SIZE(e.buildings) DESC, e.lastName", Employee.class)
                        .getResultList());
    }

    public static List<Employee> getEmployeesSortedByName() {
        return SessionFactoryUtil.getSessionFactory().fromSession(session ->
                session.createQuery("SELECT e FROM Employee e ORDER BY e.firstName, e.lastName", Employee.class)
                        .getResultList());
    }

    public static Employee getEmployeeWithFewestBuildings(long companyId) {
        return SessionFactoryUtil.getSessionFactory().fromSession(session ->
                session.createQuery("SELECT e FROM Employee e " +
                                "WHERE e.company.id = :companyId " +
                                "ORDER BY SIZE(e.buildings), e.id", Employee.class)
                        .setParameter("companyId", companyId)
                        .setMaxResults(1)
                        .getSingleResultOrNull());
    }

    public static void updateEmployee(long id, Employee employee) {
        SessionFactoryUtil.getSessionFactory().inTransaction(session -> {
            Employee existing = session.find(Employee.class, id);
            if (existing == null) {
                throw new IllegalArgumentException("Employee with id " + id + " not found");
            }
            existing.setFirstName(employee.getFirstName());
            existing.setLastName(employee.getLastName());
            existing.setHireDate(employee.getHireDate());
        });
    }

    public static void deleteEmployee(long id) {
        SessionFactoryUtil.getSessionFactory().inTransaction(session -> {
            Employee existing = session.find(Employee.class, id);
            if (existing == null) {
                throw new IllegalArgumentException("Employee with id " + id + " not found");
            }
            session.remove(existing);
        });
    }

    public static List<EmployeeBuildingCountDto> getEmployeesWithBuildingCount(long companyId) {
        return SessionFactoryUtil.getSessionFactory().fromSession(session ->
                session.createQuery("SELECT new org.informatics.dto.EmployeeBuildingCountDto(" +
                                "e.id, e.firstName, e.lastName, COUNT(b)) " +
                                "FROM Employee e LEFT JOIN e.buildings b " +
                                "WHERE e.company.id = :companyId " +
                                "GROUP BY e.id, e.firstName, e.lastName " +
                                "ORDER BY COUNT(b) DESC, e.lastName", EmployeeBuildingCountDto.class)
                        .setParameter("companyId", companyId)
                        .getResultList());
    }
}
