package org.informatics.service;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import org.informatics.dao.BuildingDao;
import org.informatics.dao.EmployeeDao;
import org.informatics.data.Building;
import org.informatics.data.Employee;
import org.informatics.dto.EmployeeBuildingCountDto;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class EmployeeService {

    public static void createEmployee(Employee employee, long companyId) {
        try {
            EmployeeDao.createEmployee(employee, companyId);
        } catch (ConstraintViolationException e) {
            throw new IllegalArgumentException(e.getConstraintViolations().stream()
                    .map(ConstraintViolation::getMessage).sorted().collect(Collectors.joining("; ")));
        }
    }

    public static Employee getEmployee(long id) {
        Employee employee = EmployeeDao.getEmployee(id);
        if (employee == null) {
            throw new IllegalArgumentException("Employee with id " + id + " not found!");
        }
        return employee;
    }

    public static List<Employee> getEmployees() {
        return EmployeeDao.getEmployees();
    }

    public static List<Employee> getEmployeesByCompany(long companyId) {
        return EmployeeDao.getEmployeesByCompany(companyId);
    }

    public static List<Employee> getEmployeesSortedByName() {
        return EmployeeDao.getEmployeesSortedByName();
    }

    public static List<Employee> getEmployeesSortedByBuildingCount() {
        return EmployeeDao.getEmployeesSortedByBuildingCount();
    }

    public static List<EmployeeBuildingCountDto> getEmployeesWithBuildingCount(long companyId) {
        return EmployeeDao.getEmployeesWithBuildingCount(companyId);
    }

    public static void updateEmployee(long id, Employee employee) {
        try {
            EmployeeDao.updateEmployee(id, employee);
        } catch (ConstraintViolationException e) {
            throw new IllegalArgumentException(e.getConstraintViolations().stream()
                    .map(ConstraintViolation::getMessage).sorted().collect(Collectors.joining("; ")));
        }
    }


    public static void dismissEmployee(long employeeId, long companyId) {
        for (Building building : BuildingDao.getBuildingsByEmployee(employeeId)) {
            EmployeeBuildingCountDto receiver = EmployeeDao.getEmployeesWithBuildingCount(companyId).stream()
                    .filter(e -> e.getEmployeeId() != employeeId)
                    .min(Comparator.comparingLong(EmployeeBuildingCountDto::getBuildingCount))
                    .orElseThrow(() -> new IllegalStateException(
                            "There is no other employee to take over the buildings!"));
            BuildingDao.updateBuildingEmployee(building.getId(), receiver.getEmployeeId());
        }
        EmployeeDao.deleteEmployee(employeeId);
    }
}