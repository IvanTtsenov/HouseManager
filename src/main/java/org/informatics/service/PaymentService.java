package org.informatics.service;

import org.informatics.dao.ApartmentDao;
import org.informatics.dao.CompanyDao;
import org.informatics.dto.ApartmentInfoDto;
import org.informatics.dto.ApartmentPaidDto;
import org.informatics.dto.DueAmountDto;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class PaymentService {

    private static final Path FILE = Path.of("payments.txt");
    private static final String HEADER =
            "date;company;employee;building;apartment;amount";

    public static void payFee(long apartmentId, BigDecimal amount, LocalDate date) {
        if (amount == null || amount.signum() <= 0) {
            throw new IllegalArgumentException("The amount must be greater than zero!");
        }
        ApartmentInfoDto assignment = ApartmentDao.getApartmentInfo(apartmentId);
        if (assignment == null) {
            throw new IllegalArgumentException("Apartment with id " + apartmentId + " not found!");
        }
        amount = amount.setScale(2, RoundingMode.HALF_UP);

        ApartmentDao.addPayment(apartmentId, amount);
        writeToFile(assignment, amount, date);
    }

    public static List<DueAmountDto> getCompaniesByRevenue() {
        List<DueAmountDto> result = new ArrayList<>(ApartmentDao.getRevenueByCompany());
        Set<Long> withRevenue = result.stream().map(DueAmountDto::getId).collect(Collectors.toSet());
        CompanyDao.getCompanies().stream()
                .filter(c -> !withRevenue.contains(c.getId()))
                .forEach(c -> result.add(new DueAmountDto(c.getId(), c.getName(), BigDecimal.ZERO)));
        return result;
    }

    public static List<ApartmentPaidDto> getPaidByCompany(long companyId) {
        return ApartmentDao.getPaidApartmentsByCompany(companyId);
    }

    public static List<ApartmentPaidDto> getPaidByBuilding(long buildingId) {
        return ApartmentDao.getPaidApartmentsByBuilding(buildingId);
    }

    public static List<ApartmentPaidDto> getPaidByEmployee(long employeeId) {
        return ApartmentDao.getPaidApartmentsByEmployee(employeeId);
    }

    public static BigDecimal totalPaid(List<ApartmentPaidDto> apartments) {
        return apartments.stream().map(ApartmentPaidDto::getTotalPaid).reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    private static void writeToFile(ApartmentInfoDto assignment, BigDecimal amount, LocalDate date) {
        String line = String.join(";", date.toString(),
                clean(assignment.getCompanyName()),
                clean(assignment.getEmployeeFirstName() + " " + assignment.getEmployeeLastName()),
                clean(assignment.getBuildingAddress()),
                String.valueOf(assignment.getApartmentNumber()),
                amount.toPlainString());
        try {
            if (!Files.exists(FILE)) {
                Files.writeString(FILE, HEADER + System.lineSeparator(), StandardCharsets.UTF_8,
                        StandardOpenOption.CREATE);
            }
            Files.writeString(FILE, line + System.lineSeparator(), StandardCharsets.UTF_8,
                    StandardOpenOption.CREATE, StandardOpenOption.APPEND);
        } catch (IOException e) {
            throw new UncheckedIOException("Cannot write to " + FILE + "!", e);
        }
    }

    private static String clean(String text) {
        return text.replace(';', ',').replace('\n', ' ').replace('\r', ' ');
    }
}
