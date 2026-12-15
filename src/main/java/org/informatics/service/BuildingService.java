package org.informatics.service;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import org.informatics.dao.ApartmentDao;
import org.informatics.dao.BuildingDao;
import org.informatics.dao.EmployeeDao;
import org.informatics.data.Apartment;
import org.informatics.data.Building;
import org.informatics.data.Employee;

import java.util.List;
import java.util.stream.Collectors;

public class BuildingService {

    public static void addBuilding(Building building, long companyId) {
        Employee employee = EmployeeDao.getEmployeeWithFewestBuildings(companyId);
        if (employee == null) {
            throw new IllegalStateException("The company has no employees to serve the building!");
        }
        try {
            BuildingDao.createBuilding(building, companyId, employee.getId());
        } catch (ConstraintViolationException e) {
            throw new IllegalArgumentException(e.getConstraintViolations().stream()
                    .map(ConstraintViolation::getMessage).sorted().collect(Collectors.joining("; ")));
        }
    }

    public static void updateBuilding(long id, Building building) {
        try {
            BuildingDao.updateBuilding(id, building);
        } catch (ConstraintViolationException e) {
            throw new IllegalArgumentException(e.getConstraintViolations().stream()
                    .map(ConstraintViolation::getMessage).sorted().collect(Collectors.joining("; ")));
        }
    }

    public static void deleteBuilding(long id) {

        BuildingDao.deleteBuilding(id);
    }

    public static List<Building> getBuildingsByCompany(long companyId) {
        return BuildingDao.getBuildingsByCompany(companyId);
    }

    public static List<Building> getBuildingsByEmployee(long employeeId) {
        return BuildingDao.getBuildingsByEmployee(employeeId);
    }

    public static long countBuildingsByEmployee(long employeeId) {
        return BuildingDao.countBuildingsByEmployee(employeeId);
    }

    public static List<Apartment> getApartmentsInBuilding(long buildingId) {
        return ApartmentDao.getApartmentsByBuilding(buildingId);
    }

    public static long countApartmentsInBuilding(long buildingId) {
        return ApartmentDao.countApartmentsByBuilding(buildingId);
    }
}