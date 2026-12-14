package org.informatics.service;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import org.informatics.dao.ApartmentDao;
import org.informatics.dao.BuildingDao;
import org.informatics.dao.CompanyDao;
import org.informatics.dao.EmployeeDao;
import org.informatics.dao.FeesDao;
import org.informatics.data.Apartment;
import org.informatics.data.Building;
import org.informatics.data.Company;
import org.informatics.data.Fees;
import org.informatics.dto.ApartmentFeeDto;
import org.informatics.dto.DueAmountDto;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.Period;
import java.util.List;
import java.util.stream.Collectors;

public class FeeService {

    private static final int ELEVATOR_MIN_AGE = 7;

    public static void addFees(Fees fees, long buildingId) {
        try {
            FeesDao.createFees(fees, buildingId);
        } catch (ConstraintViolationException e) {
            throw new IllegalArgumentException(e.getConstraintViolations().stream()
                    .map(ConstraintViolation::getMessage).sorted().collect(Collectors.joining("; ")));
        }
    }


    public static BigDecimal calculateApartmentFee(Apartment apartment, Fees fees, LocalDate date) {
        long elevatorUsers = apartment.getResidents().stream()
                .filter(r -> r.isUseElevator()
                        && Period.between(r.getBirthDate(), date).getYears() > ELEVATOR_MIN_AGE)
                .count();

        return apartment.getApartmentSize().multiply(fees.getPricePerArea())
                .add(fees.getElevatorFee().multiply(BigDecimal.valueOf(elevatorUsers)))
                .add(fees.getPetFee().multiply(BigDecimal.valueOf(apartment.getPets())))
                .setScale(2, RoundingMode.HALF_UP);
    }

    public static List<ApartmentFeeDto> getApartmentFees(long buildingId, LocalDate date) {
        Fees fees = FeesDao.getFeesValidOn(buildingId, date);
        if (fees == null) {
            throw new IllegalStateException("No fees are defined for building " + buildingId + " on " + date + "!");
        }
        return ApartmentDao.getApartmentsByBuildingWithResidents(buildingId).stream()
                .map(a -> new ApartmentFeeDto(a.getId(), buildingId, a.getFloor(),
                        a.getApartmentNumber(), calculateApartmentFee(a, fees, date)))
                .toList();
    }

    public static void updateFees(long feesId, Fees fees) {
        try {
            FeesDao.updateFees(feesId, fees);
        } catch (ConstraintViolationException e) {
            throw new IllegalArgumentException(e.getConstraintViolations().stream()
                    .map(ConstraintViolation::getMessage).sorted().collect(Collectors.joining("; ")));
        }
    }

    public static void deleteFees(long feesId) {
        FeesDao.deleteFees(feesId);
    }

    public static DueAmountDto getDueByBuilding(Building building, LocalDate date) {
        BigDecimal total = getApartmentFees(building.getId(), date).stream()
                .map(ApartmentFeeDto::getAmountDue)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        return new DueAmountDto(building.getId(), building.getAddress(), total);
    }

    public static List<DueAmountDto> getDueByBuildings(long companyId, LocalDate date) {
        return BuildingDao.getBuildingsByCompany(companyId).stream()
                .map(b -> getDueByBuilding(b, date))
                .toList();
    }

    public static List<DueAmountDto> getDueByEmployee(long companyId, LocalDate date) {
        return EmployeeDao.getEmployeesByCompany(companyId).stream().map(e -> {
            BigDecimal total = BuildingDao.getBuildingsByEmployee(e.getId()).stream()
                    .map(b -> getDueByBuilding(b, date).getTotalDue())
                    .reduce(BigDecimal.ZERO, BigDecimal::add);
            return new DueAmountDto(e.getId(), e.getFirstName() + " " + e.getLastName(), total);
        }).toList();
    }

    public static DueAmountDto getDueByCompany(long companyId, LocalDate date) {
        Company company = CompanyDao.getCompany(companyId);
        if (company == null) {
            throw new IllegalArgumentException("Company with id " + companyId + " not found!");
        }
        BigDecimal total = getDueByBuildings(companyId, date).stream()
                .map(DueAmountDto::getTotalDue)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        return new DueAmountDto(company.getId(), company.getName(), total);
    }
}