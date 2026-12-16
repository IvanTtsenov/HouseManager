
package org.informatics.dao;

import org.informatics.config.SessionFactoryUtil;
import org.informatics.data.Apartment;
import org.informatics.data.Building;
import org.informatics.data.Company;
import org.informatics.data.Employee;
import org.informatics.data.Owner;
import org.informatics.dto.ApartmentInfoDto;
import org.informatics.dto.ApartmentPaidDto;
import org.informatics.dto.DueAmountDto;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.junit.jupiter.api.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ApartmentDaoTest {

    private static SessionFactory sessionFactory;

    @BeforeAll
    static void setup() {
        sessionFactory = SessionFactoryUtil.getSessionFactory();
    }

    @BeforeEach
    void initTests() {
        sessionFactory.getSchemaManager().truncateMappedObjects();
    }

    @AfterEach
    void endTests() {
        sessionFactory.getSchemaManager().truncateMappedObjects();
    }

    @AfterAll
    static void close() {
        if (sessionFactory != null) {
            sessionFactory.close();
        }
    }

    private long persistBuilding(String address) {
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

        try (Session session = sessionFactory.openSession()) {
            Transaction transaction = session.beginTransaction();

            session.persist(company);
            session.persist(employee);
            session.persist(building);

            transaction.commit();
        }

        return building.getId();
    }

    private long persistApartment(long buildingId, short floor, short number) {
        Apartment apartment = Apartment.builder()
                .floor(floor)
                .apartmentNumber(number)
                .apartmentSize(new BigDecimal("80.00"))
                .pets(0)
                .owners(new HashSet<>())
                .build();

        ApartmentDao.createApartment(apartment, buildingId);

        return apartment.getId();
    }

    private long persistOwner() {
        Owner owner = Owner.builder()
                .firstName("Peter")
                .lastName("Petrov")
                .build();

        try (Session session = sessionFactory.openSession()) {
            Transaction transaction = session.beginTransaction();
            session.persist(owner);
            transaction.commit();
        }

        return owner.getId();
    }

    private long getCompanyId(long buildingId) {
        return sessionFactory.fromSession(session ->
                session.find(Building.class, buildingId).getCompany().getId());
    }

    private long getEmployeeId(long buildingId) {
        return sessionFactory.fromSession(session ->
                session.find(Building.class, buildingId).getEmployee().getId());
    }

    private long getOwnerCount(long apartmentId) {
        return sessionFactory.fromSession(session ->
                session.createQuery(
                                "SELECT COUNT(o) FROM Apartment a JOIN a.owners o WHERE a.id = :id",
                                Long.class)
                        .setParameter("id", apartmentId)
                        .getSingleResult());
    }

    @Test
    public void givenApartment_whenCreate_thenApartmentIsSaved() {
        long buildingId = persistBuilding("Sofia");

        long apartmentId = persistApartment(buildingId, (short) 2, (short) 10);

        Apartment found = ApartmentDao.getApartment(apartmentId);

        assertEquals(10, found.getApartmentNumber());
        assertEquals(2, found.getFloor());
        assertEquals(buildingId, found.getBuilding().getId());
    }

    @Test
    public void givenInvalidBuildingId_whenCreateApartment_thenThrowException() {
        Apartment apartment = Apartment.builder()
                .floor((short) 1)
                .apartmentNumber((short) 1)
                .apartmentSize(new BigDecimal("60.00"))
                .pets(0)
                .owners(new HashSet<>())
                .build();

        assertThrows(IllegalArgumentException.class,
                () -> ApartmentDao.createApartment(apartment, 999));
    }

    @Test
    public void givenApartment_whenGetApartment_thenReturnApartment() {
        long buildingId = persistBuilding("Sofia");
        long apartmentId = persistApartment(buildingId, (short) 1, (short) 5);

        Apartment apartment = ApartmentDao.getApartment(apartmentId);

        assertNotNull(apartment);
        assertEquals(5, apartment.getApartmentNumber());
    }

    @Test
    public void givenInvalidId_whenGetApartment_thenReturnNull() {
        assertNull(ApartmentDao.getApartment(999));
    }

    @Test
    public void givenApartments_whenGetApartments_thenReturnAllApartments() {
        long buildingId = persistBuilding("Sofia");

        persistApartment(buildingId, (short) 1, (short) 1);
        persistApartment(buildingId, (short) 2, (short) 2);

        List<Apartment> apartments = ApartmentDao.getApartments();

        assertEquals(2, apartments.size());
    }

    @Test
    public void givenApartments_whenGetByBuilding_thenReturnOrderedApartments() {
        long buildingId = persistBuilding("Sofia");
        long anotherBuildingId = persistBuilding("Plovdiv");

        persistApartment(buildingId, (short) 2, (short) 3);
        persistApartment(buildingId, (short) 1, (short) 2);
        persistApartment(anotherBuildingId, (short) 1, (short) 1);

        List<Apartment> apartments =
                ApartmentDao.getApartmentsByBuilding(buildingId);

        assertEquals(2, apartments.size());
        assertEquals(2, apartments.get(0).getApartmentNumber());
        assertEquals(3, apartments.get(1).getApartmentNumber());
    }

    @Test
    public void givenApartments_whenGetByBuildingWithResidents_thenReturnApartments() {
        long buildingId = persistBuilding("Sofia");

        persistApartment(buildingId, (short) 1, (short) 1);
        persistApartment(buildingId, (short) 2, (short) 2);

        List<Apartment> apartments =
                ApartmentDao.getApartmentsByBuildingWithResidents(buildingId);

        assertEquals(2, apartments.size());
        assertEquals(0, apartments.get(0).getResidents().size());
    }

    @Test
    public void givenApartment_whenGetWithResidents_thenReturnApartment() {
        long buildingId = persistBuilding("Sofia");
        long apartmentId = persistApartment(buildingId, (short) 1, (short) 1);

        Apartment apartment = ApartmentDao.getApartmentWithResidents(apartmentId);

        assertNotNull(apartment);
        assertEquals(0, apartment.getResidents().size());
    }

    @Test
    public void givenInvalidId_whenGetApartmentWithResidents_thenReturnNull() {
        assertNull(ApartmentDao.getApartmentWithResidents(999));
    }

    @Test
    public void givenApartments_whenCountByBuilding_thenReturnCorrectCount() {
        long buildingId = persistBuilding("Sofia");

        persistApartment(buildingId, (short) 1, (short) 1);
        persistApartment(buildingId, (short) 2, (short) 2);

        assertEquals(2, ApartmentDao.countApartmentsByBuilding(buildingId));
    }

    @Test
    public void givenApartment_whenUpdate_thenSaveNewValues() {
        long buildingId = persistBuilding("Sofia");
        long apartmentId = persistApartment(buildingId, (short) 1, (short) 1);

        Apartment updated = Apartment.builder()
                .floor((short) 3)
                .apartmentNumber((short) 10)
                .apartmentSize(new BigDecimal("100.00"))
                .pets(2)
                .build();

        ApartmentDao.updateApartment(apartmentId, updated);

        Apartment found = ApartmentDao.getApartment(apartmentId);

        assertEquals(3, found.getFloor());
        assertEquals(10, found.getApartmentNumber());
        assertEquals(new BigDecimal("100.00"), found.getApartmentSize());
        assertEquals(2, found.getPets());
    }

    @Test
    public void givenInvalidId_whenUpdateApartment_thenThrowException() {
        Apartment apartment = Apartment.builder()
                .floor((short) 1)
                .apartmentNumber((short) 1)
                .apartmentSize(new BigDecimal("60.00"))
                .pets(0)
                .build();

        assertThrows(IllegalArgumentException.class,
                () -> ApartmentDao.updateApartment(999, apartment));
    }

    @Test
    public void givenApartmentAndOwner_whenAddOwner_thenOwnerIsAdded() {
        long buildingId = persistBuilding("Sofia");
        long apartmentId = persistApartment(buildingId, (short) 1, (short) 1);
        long ownerId = persistOwner();

        ApartmentDao.addOwner(apartmentId, ownerId);

        assertEquals(1, getOwnerCount(apartmentId));
    }

    @Test
    public void givenInvalidApartmentId_whenAddOwner_thenThrowException() {
        long ownerId = persistOwner();

        assertThrows(IllegalArgumentException.class,
                () -> ApartmentDao.addOwner(999, ownerId));
    }

    @Test
    public void givenApartmentWithOwner_whenRemoveOwner_thenOwnerIsRemoved() {
        long buildingId = persistBuilding("Sofia");
        long apartmentId = persistApartment(buildingId, (short) 1, (short) 1);
        long ownerId = persistOwner();

        ApartmentDao.addOwner(apartmentId, ownerId);
        ApartmentDao.removeOwner(apartmentId, ownerId);

        assertEquals(0, getOwnerCount(apartmentId));
    }

    @Test
    public void givenInvalidApartmentId_whenRemoveOwner_thenThrowException() {
        long ownerId = persistOwner();

        assertThrows(IllegalArgumentException.class,
                () -> ApartmentDao.removeOwner(999, ownerId));
    }

    @Test
    public void givenApartment_whenDelete_thenApartmentIsRemoved() {
        long buildingId = persistBuilding("Sofia");
        long apartmentId = persistApartment(buildingId, (short) 1, (short) 1);

        ApartmentDao.deleteApartment(apartmentId);

        assertNull(ApartmentDao.getApartment(apartmentId));
    }

    @Test
    public void givenInvalidId_whenDeleteApartment_thenThrowException() {
        assertThrows(IllegalArgumentException.class,
                () -> ApartmentDao.deleteApartment(999));
    }

    @Test
    public void givenApartment_whenGetInfo_thenReturnCorrectInformation() {
        long buildingId = persistBuilding("Sofia");
        long apartmentId = persistApartment(buildingId, (short) 2, (short) 10);

        ApartmentInfoDto info = ApartmentDao.getApartmentInfo(apartmentId);

        assertEquals(apartmentId, info.getApartmentId());
        assertEquals(10, info.getApartmentNumber());
        assertEquals("Sofia", info.getBuildingAddress());
        assertEquals("Ivan", info.getEmployeeFirstName());
        assertEquals("Ivanov", info.getEmployeeLastName());
        assertEquals("Test Company", info.getCompanyName());
    }

    @Test
    public void givenInvalidId_whenGetApartmentInfo_thenReturnNull() {
        assertNull(ApartmentDao.getApartmentInfo(999));
    }

    @Test
    public void givenApartment_whenAddPayment_thenIncreaseTotalPaid() {
        long buildingId = persistBuilding("Sofia");
        long apartmentId = persistApartment(buildingId, (short) 1, (short) 1);

        ApartmentDao.addPayment(apartmentId, new BigDecimal("50.00"));
        ApartmentDao.addPayment(apartmentId, new BigDecimal("25.00"));

        assertEquals(new BigDecimal("75.00"),
                ApartmentDao.getApartment(apartmentId).getTotalPaid());
    }

    @Test
    public void givenInvalidId_whenAddPayment_thenThrowException() {
        assertThrows(IllegalArgumentException.class,
                () -> ApartmentDao.addPayment(999, new BigDecimal("50.00")));
    }

    @Test
    public void givenPaidApartments_whenGetRevenueByCompany_thenReturnTotal() {
        long buildingId = persistBuilding("Sofia");

        long firstApartment = persistApartment(buildingId, (short) 1, (short) 1);
        long secondApartment = persistApartment(buildingId, (short) 2, (short) 2);

        ApartmentDao.addPayment(firstApartment, new BigDecimal("100.00"));
        ApartmentDao.addPayment(secondApartment, new BigDecimal("200.00"));

        List<DueAmountDto> revenue = ApartmentDao.getRevenueByCompany();

        assertEquals(1, revenue.size());
        assertEquals("Test Company", revenue.get(0).getName());
        assertEquals(new BigDecimal("300.00"), revenue.get(0).getTotalDue());
    }

    @Test
    public void givenPaidApartments_whenGetPaidByCompany_thenReturnPaidApartments() {
        long buildingId = persistBuilding("Sofia");
        long companyId = getCompanyId(buildingId);

        long paidApartment = persistApartment(buildingId, (short) 1, (short) 1);
        persistApartment(buildingId, (short) 2, (short) 2);

        ApartmentDao.addPayment(paidApartment, new BigDecimal("100.00"));

        List<ApartmentPaidDto> apartments =
                ApartmentDao.getPaidApartmentsByCompany(companyId);

        assertEquals(1, apartments.size());
        assertEquals(1, apartments.get(0).getApartmentNumber());
        assertEquals(new BigDecimal("100.00"), apartments.get(0).getTotalPaid());
    }

    @Test
    public void givenPaidApartments_whenGetPaidByBuilding_thenReturnPaidApartments() {
        long buildingId = persistBuilding("Sofia");
        long anotherBuildingId = persistBuilding("Plovdiv");

        long paidApartment = persistApartment(buildingId, (short) 1, (short) 1);
        persistApartment(anotherBuildingId, (short) 1, (short) 2);

        ApartmentDao.addPayment(paidApartment, new BigDecimal("100.00"));

        List<ApartmentPaidDto> apartments =
                ApartmentDao.getPaidApartmentsByBuilding(buildingId);

        assertEquals(1, apartments.size());
        assertEquals("Sofia", apartments.get(0).getBuildingAddress());
    }

    @Test
    public void givenPaidApartments_whenGetPaidByEmployee_thenReturnPaidApartments() {
        long buildingId = persistBuilding("Sofia");
        long employeeId = getEmployeeId(buildingId);

        long apartmentId = persistApartment(buildingId, (short) 1, (short) 1);

        ApartmentDao.addPayment(apartmentId, new BigDecimal("150.00"));

        List<ApartmentPaidDto> apartments =
                ApartmentDao.getPaidApartmentsByEmployee(employeeId);

        assertEquals(1, apartments.size());
        assertEquals(1, apartments.get(0).getApartmentNumber());
        assertEquals(new BigDecimal("150.00"), apartments.get(0).getTotalPaid());
    }
}
