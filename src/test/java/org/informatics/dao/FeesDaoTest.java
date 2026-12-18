package org.informatics.dao;

import org.informatics.data.Building;
import org.informatics.data.Company;
import org.informatics.data.Employee;
import org.informatics.data.Fees;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import static org.informatics.config.SessionFactoryUtil.getSessionFactory;
import static org.junit.jupiter.api.Assertions.*;

class FeesDaoTest {

    @BeforeEach
    void initTests(){
        getSessionFactory().getSchemaManager().truncateMappedObjects();
    }

    @AfterEach
    void endTests(){
        getSessionFactory().getSchemaManager().truncateMappedObjects();
    }

    private Building persistBuilding(String address) {
        Company company = Company.builder()
                .name("Test Company")
                .build();

        Employee employee = Employee.builder()
                .firstName("Ivan")
                .lastName("Ivanov")
                .hireDate(LocalDate.of(2020, 1, 1))
                .company(company)
                .build();

        Building building = Building.builder()
                .address(address)
                .numberOfFloors((short) 5)
                .builtArea(new BigDecimal("500.00"))
                .commonArea(new BigDecimal("50.00"))
                .company(company)
                .employee(employee)
                .build();

        getSessionFactory().inTransaction(session -> {
            session.persist(company);
            session.persist(employee);
            session.persist(building);
        });

        return building;
    }

    private Fees persistFees(String pricePerArea, LocalDate fromDate, Building building) {
        Fees fees = Fees.builder()
                .pricePerArea(new BigDecimal(pricePerArea))
                .elevatorFee(new BigDecimal("5.00"))
                .petFee(new BigDecimal("3.00"))
                .fromDate(fromDate)
                .building(building)
                .build();

        getSessionFactory().inTransaction(session -> session.persist(fees));

        return fees;
    }

    @Test
    public void checkIfFeesAreSavedWhenCreated(){
        Building building = persistBuilding("Sofia");

        Fees fees = Fees.builder()
                .pricePerArea(new BigDecimal("1.20"))
                .elevatorFee(new BigDecimal("5.00"))
                .petFee(new BigDecimal("3.00"))
                .fromDate(LocalDate.of(2020, 1, 1))
                .build();

        FeesDao.createFees(fees, building.getId());

        List<Fees> found = FeesDao.getFeesByBuilding(building.getId());

        assertEquals(1, found.size());
        assertEquals(fees.getId(), found.getFirst().getId());
        assertEquals(new BigDecimal("1.20"), found.getFirst().getPricePerArea());
    }

    @Test
    public void checkIfExceptionIsThrownWhenCreatingFeesWithInvalidBuildingId(){
        Fees fees = Fees.builder()
                .pricePerArea(new BigDecimal("1.20"))
                .elevatorFee(new BigDecimal("5.00"))
                .petFee(new BigDecimal("3.00"))
                .fromDate(LocalDate.of(2020, 1, 1))
                .build();

        assertThrows(IllegalArgumentException.class,
                () -> FeesDao.createFees(fees, 999));
    }

    @Test
    public void checkIfFeesAreReturnedWhenGettingExistingFees(){
        Building building = persistBuilding("Sofia");
        Fees fees = persistFees("1.20", LocalDate.of(2020, 1, 1), building);

        Fees found = FeesDao.getFees(fees.getId());

        assertNotNull(found);
        assertEquals(new BigDecimal("1.20"), found.getPricePerArea());
    }

    @Test
    public void checkIfNullIsReturnedWhenGettingFeesWithInvalidId(){
        assertNull(FeesDao.getFees(999));
    }

    @Test
    public void checkIfAllFeesAreReturnedWhenGettingAllFees(){
        Building building = persistBuilding("Sofia");
        Building anotherBuilding = persistBuilding("Plovdiv");
        persistFees("1.20", LocalDate.of(2020, 1, 1), building);
        persistFees("1.50", LocalDate.of(2020, 1, 1), anotherBuilding);

        List<Fees> fees = FeesDao.getAllFees();

        assertEquals(2, fees.size());
    }

    @Test
    public void checkIfOnlyFeesOfBuildingAreReturnedNewestFirstWhenGettingByBuilding(){
        Building building = persistBuilding("Sofia");
        Building anotherBuilding = persistBuilding("Plovdiv");
        persistFees("1.20", LocalDate.of(2020, 1, 1), building);
        persistFees("1.40", LocalDate.of(2024, 1, 1), building);
        persistFees("1.50", LocalDate.of(2022, 1, 1), anotherBuilding);

        List<Fees> fees = FeesDao.getFeesByBuilding(building.getId());

        assertEquals(2, fees.size());
        assertEquals(LocalDate.of(2024, 1, 1), fees.get(0).getFromDate());
        assertEquals(LocalDate.of(2020, 1, 1), fees.get(1).getFromDate());
    }

    @Test
    public void checkIfNewValuesAreSavedWhenFeesAreUpdated(){
        Building building = persistBuilding("Sofia");
        Fees fees = persistFees("1.20", LocalDate.of(2020, 1, 1), building);

        Fees updated = Fees.builder()
                .pricePerArea(new BigDecimal("2.00"))
                .elevatorFee(new BigDecimal("6.00"))
                .petFee(new BigDecimal("4.00"))
                .fromDate(LocalDate.of(2021, 1, 1))
                .build();

        FeesDao.updateFees(fees.getId(), updated);

        Fees found = FeesDao.getFees(fees.getId());

        assertEquals(new BigDecimal("2.00"), found.getPricePerArea());
        assertEquals(new BigDecimal("6.00"), found.getElevatorFee());
        assertEquals(new BigDecimal("4.00"), found.getPetFee());
        assertEquals(LocalDate.of(2021, 1, 1), found.getFromDate());
    }

    @Test
    public void checkIfExceptionIsThrownWhenUpdatingFeesWithInvalidId(){
        Fees fees = Fees.builder()
                .pricePerArea(new BigDecimal("2.00"))
                .elevatorFee(new BigDecimal("6.00"))
                .petFee(new BigDecimal("4.00"))
                .fromDate(LocalDate.of(2021, 1, 1))
                .build();

        assertThrows(IllegalArgumentException.class,
                () -> FeesDao.updateFees(999, fees));
    }

    @Test
    public void checkIfFeesAreRemovedWhenDeleted(){
        Building building = persistBuilding("Sofia");
        Fees fees = persistFees("1.20", LocalDate.of(2020, 1, 1), building);

        FeesDao.deleteFees(fees.getId());

        assertNull(FeesDao.getFees(fees.getId()));
    }

    @Test
    public void checkIfExceptionIsThrownWhenDeletingFeesWithInvalidId(){
        assertThrows(IllegalArgumentException.class,
                () -> FeesDao.deleteFees(999));
    }

    @Test
    public void checkIfLatestFeesBeforeDateAreReturnedWhenGettingFeesValidOnDate(){
        Building building = persistBuilding("Sofia");
        persistFees("1.00", LocalDate.of(2020, 1, 1), building);
        persistFees("2.00", LocalDate.of(2024, 1, 1), building);

        Fees found = FeesDao.getFeesValidOn(building.getId(), LocalDate.of(2023, 6, 15));

        assertNotNull(found);
        assertEquals(new BigDecimal("1.00"), found.getPricePerArea());
    }

    @Test
    public void checkIfNullIsReturnedWhenNoFeesAreValidOnDate(){
        Building building = persistBuilding("Sofia");
        persistFees("2.00", LocalDate.of(2024, 1, 1), building);

        assertNull(FeesDao.getFeesValidOn(building.getId(), LocalDate.of(2020, 1, 1)));
    }
}