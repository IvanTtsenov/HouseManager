package org.informatics.dao;

import org.informatics.config.SessionFactoryUtil;
import org.informatics.data.Building;
import org.informatics.data.Company;
import org.informatics.data.Employee;

import java.util.List;


public class BuildingDao {

    public static void createBuilding(Building building, long companyId, long employeeId) {
        SessionFactoryUtil.getSessionFactory().inTransaction(session -> {
            if (session.find(Company.class, companyId) == null) {
                throw new IllegalArgumentException("Company with id " + companyId + " not found");
            }
            Employee employee = session.find(Employee.class, employeeId);
            if (employee == null) {
                throw new IllegalArgumentException("Employee with id " + employeeId + " not found");
            }
            if (employee.getCompany().getId() != companyId) {
                throw new IllegalArgumentException("Employee " + employeeId + " does not work for company " + companyId);
            }
            building.setCompany(session.getReference(Company.class, companyId));
            building.setEmployee(employee);
            session.persist(building);
        });
    }

    public static Building getBuilding(long id) {
        return SessionFactoryUtil.getSessionFactory().fromSession(session -> session.find(Building.class, id));
    }

    public static List<Building> getBuildings() {
        return SessionFactoryUtil.getSessionFactory().fromSession(session ->
                session.createQuery("SELECT b FROM Building b", Building.class)
                        .getResultList());
    }

    public static List<Building> getBuildingsByCompany(long companyId) {
        return SessionFactoryUtil.getSessionFactory().fromSession(session ->
                session.createQuery("SELECT b FROM Building b WHERE b.company.id = :companyId", Building.class)
                        .setParameter("companyId", companyId)
                        .getResultList());
    }

    public static List<Building> getBuildingsByEmployee(long employeeId) {
        return SessionFactoryUtil.getSessionFactory().fromSession(session ->
                session.createQuery("SELECT b FROM Building b WHERE b.employee.id = :employeeId", Building.class)
                        .setParameter("employeeId", employeeId)
                        .getResultList());
    }

    public static long countBuildingsByEmployee(long employeeId) {
        return SessionFactoryUtil.getSessionFactory().fromSession(session ->
                session.createQuery("SELECT COUNT(b) FROM Building b WHERE b.employee.id = :employeeId", Long.class)
                        .setParameter("employeeId", employeeId)
                        .getSingleResult());
    }

    public static long countBuildingsByCompany(long companyId) {
        return SessionFactoryUtil.getSessionFactory().fromSession(session ->
                session.createQuery("SELECT COUNT(b) FROM Building b WHERE b.company.id = :companyId", Long.class)
                        .setParameter("companyId", companyId)
                        .getSingleResult());
    }

    public static void updateBuilding(long id, Building building) {
        SessionFactoryUtil.getSessionFactory().inTransaction(session -> {
            Building existing = session.find(Building.class, id);
            if (existing == null) {
                throw new IllegalArgumentException("Building with id " + id + " not found");
            }
            existing.setAddress(building.getAddress());
            existing.setNumberOfFloors(building.getNumberOfFloors());
            existing.setBuiltArea(building.getBuiltArea());
            existing.setCommonArea(building.getCommonArea());
        });
    }

    // Changes building employee in case employee no longer works for company
    public static void updateBuildingEmployee(long buildingId, long newEmployeeId) {
        SessionFactoryUtil.getSessionFactory().inTransaction(session -> {
            Building building = session.find(Building.class, buildingId);
            if (building == null) {
                throw new IllegalArgumentException("Building with id " + buildingId + " not found");
            }
            Employee employee = session.find(Employee.class, newEmployeeId);
            if (employee == null) {
                throw new IllegalArgumentException("Employee with id " + newEmployeeId + " not found");
            }
            if (employee.getCompany().getId() != building.getCompany().getId()) {
                throw new IllegalArgumentException("Employee " + newEmployeeId
                        + " does not work for the company of building " + buildingId);
            }
            building.setEmployee(employee);
        });
    }

    public static void deleteBuilding(long id) {
        SessionFactoryUtil.getSessionFactory().inTransaction(session -> {
            Building existing = session.find(Building.class, id);
            if (existing == null) {
                throw new IllegalArgumentException("Building with id " + id + " not found");
            }
            session.remove(existing);
        });
    }
}
