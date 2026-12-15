package org.informatics;

import org.informatics.dao.ApartmentDao;
import org.informatics.dao.BuildingDao;
import org.informatics.dao.FeesDao;
import org.informatics.data.*;
import org.informatics.dto.ApartmentFeeDto;
import org.informatics.service.*;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;

public class Main {

    public static void main(String[] args) {
        LocalDate today = LocalDate.now();

        //Companies
        Company company1 = new Company();
        company1.setName("Sofia Property Management");
        CompanyService.createCompany(company1);

        Company company2 = new Company();
        company2.setName("Plovdiv Home Care");
        CompanyService.createCompany(company2);

        Company company3 = new Company();
        company3.setName("Varna Property Group");
        CompanyService.createCompany(company3);

        Company company4 = new Company();
        company4.setName("Burgas Property Services");
        CompanyService.createCompany(company4);

        Company company5 = new Company();
        company5.setName("Ruse Property Management");
        CompanyService.createCompany(company5);

        Company company6 = new Company();
        company6.setName("Pleven Home Services");
        CompanyService.createCompany(company6);

        Company company7 = new Company();
        company7.setName("Stara Zagora Properties");
        CompanyService.createCompany(company7);

        Company company8 = new Company();
        company8.setName("Dobrich Property Care");
        CompanyService.createCompany(company8);

        Company company9 = new Company();
        company9.setName("Shumen Property Group");
        CompanyService.createCompany(company9);

        Company company10 = new Company();
        company10.setName("Veliko Tarnovo Properties");
        CompanyService.createCompany(company10);

        //Employees
        Employee ivan = new Employee();
        ivan.setFirstName("Ivan");
        ivan.setLastName("Petrov");
        ivan.setHireDate(LocalDate.of(2018, 3, 12));
        EmployeeService.createEmployee(ivan, company1.getId());

        Employee maria = new Employee();
        maria.setFirstName("Maria");
        maria.setLastName("Georgieva");
        maria.setHireDate(LocalDate.of(2020, 9, 1));
        EmployeeService.createEmployee(maria, company1.getId());

        Employee georgi = new Employee();
        georgi.setFirstName("Georgi");
        georgi.setLastName("Dimitrov");
        georgi.setHireDate(LocalDate.of(2022, 1, 17));
        EmployeeService.createEmployee(georgi, company2.getId());

        Employee elena = new Employee();
        elena.setFirstName("Elena");
        elena.setLastName("Ivanova");
        elena.setHireDate(LocalDate.of(2019, 6, 3));
        EmployeeService.createEmployee(elena, company3.getId());

        Employee nikolay = new Employee();
        nikolay.setFirstName("Nikolay");
        nikolay.setLastName("Todorov");
        nikolay.setHireDate(LocalDate.of(2021, 11, 22));
        EmployeeService.createEmployee(nikolay, company4.getId());

        Employee petar = new Employee();
        petar.setFirstName("Petar");
        petar.setLastName("Stoyanov");
        petar.setHireDate(LocalDate.of(2017, 4, 5));
        EmployeeService.createEmployee(petar, company5.getId());

        Employee dimitar = new Employee();
        dimitar.setFirstName("Dimitar");
        dimitar.setLastName("Kolev");
        dimitar.setHireDate(LocalDate.of(2023, 2, 14));
        EmployeeService.createEmployee(dimitar, company6.getId());

        Employee anna = new Employee();
        anna.setFirstName("Anna");
        anna.setLastName("Stoyanova");
        anna.setHireDate(LocalDate.of(2016, 8, 19));
        EmployeeService.createEmployee(anna, company7.getId());

        Employee stefan = new Employee();
        stefan.setFirstName("Stefan");
        stefan.setLastName("Hristov");
        stefan.setHireDate(LocalDate.of(2020, 5, 11));
        EmployeeService.createEmployee(stefan, company8.getId());

        Employee vesela = new Employee();
        vesela.setFirstName("Vesela");
        vesela.setLastName("Nikolova");
        vesela.setHireDate(LocalDate.of(2015, 10, 7));
        EmployeeService.createEmployee(vesela, company9.getId());

        Employee boris = new Employee();
        boris.setFirstName("Boris");
        boris.setLastName("Angelov");
        boris.setHireDate(LocalDate.of(2024, 1, 8));
        EmployeeService.createEmployee(boris, company10.getId());

        //Buildings
        Building building1 = new Building();
        building1.setAddress("Vitosha 12, Sofia");
        building1.setNumberOfFloors((short) 6);
        building1.setBuiltArea(new BigDecimal("900.00"));
        building1.setCommonArea(new BigDecimal("100.00"));
        BuildingService.addBuilding(building1, company1.getId());

        Building building2 = new Building();
        building2.setAddress("Graf Ignatiev 5, Sofia");
        building2.setNumberOfFloors((short) 5);
        building2.setBuiltArea(new BigDecimal("700.00"));
        building2.setCommonArea(new BigDecimal("80.00"));
        BuildingService.addBuilding(building2, company1.getId());

        Building building3 = new Building();
        building3.setAddress("Knyaz Boris 10, Plovdiv");
        building3.setNumberOfFloors((short) 4);
        building3.setBuiltArea(new BigDecimal("500.00"));
        building3.setCommonArea(new BigDecimal("60.00"));
        BuildingService.addBuilding(building3, company2.getId());

        Building building4 = new Building();
        building4.setAddress("Primorski 20, Varna");
        building4.setNumberOfFloors((short) 8);
        building4.setBuiltArea(new BigDecimal("1200.00"));
        building4.setCommonArea(new BigDecimal("150.00"));
        BuildingService.addBuilding(building4, company3.getId());

        Building building5 = new Building();
        building5.setAddress("Aleksandrovska 14, Burgas");
        building5.setNumberOfFloors((short) 5);
        building5.setBuiltArea(new BigDecimal("800.00"));
        building5.setCommonArea(new BigDecimal("90.00"));
        BuildingService.addBuilding(building5, company4.getId());

        Building building6 = new Building();
        building6.setAddress("Borisova 18, Ruse");
        building6.setNumberOfFloors((short) 6);
        building6.setBuiltArea(new BigDecimal("950.00"));
        building6.setCommonArea(new BigDecimal("110.00"));
        BuildingService.addBuilding(building6, company5.getId());

        Building building7 = new Building();
        building7.setAddress("Vasil Levski 7, Pleven");
        building7.setNumberOfFloors((short) 7);
        building7.setBuiltArea(new BigDecimal("1050.00"));
        building7.setCommonArea(new BigDecimal("125.00"));
        BuildingService.addBuilding(building7, company6.getId());

        Building building8 = new Building();
        building8.setAddress("Tsar Simeon 22, Stara Zagora");
        building8.setNumberOfFloors((short) 5);
        building8.setBuiltArea(new BigDecimal("750.00"));
        building8.setCommonArea(new BigDecimal("85.00"));
        BuildingService.addBuilding(building8, company7.getId());

        Building building9 = new Building();
        building9.setAddress("Druzhba 4, Dobrich");
        building9.setNumberOfFloors((short) 4);
        building9.setBuiltArea(new BigDecimal("620.00"));
        building9.setCommonArea(new BigDecimal("70.00"));
        BuildingService.addBuilding(building9, company8.getId());

        Building building10 = new Building();
        building10.setAddress("Slavyanski 16, Shumen");
        building10.setNumberOfFloors((short) 6);
        building10.setBuiltArea(new BigDecimal("880.00"));
        building10.setCommonArea(new BigDecimal("95.00"));
        BuildingService.addBuilding(building10, company9.getId());

        Building building11 = new Building();
        building11.setAddress("Nezavisimost 3, Veliko Tarnovo");
        building11.setNumberOfFloors((short) 5);
        building11.setBuiltArea(new BigDecimal("790.00"));
        building11.setCommonArea(new BigDecimal("88.00"));
        BuildingService.addBuilding(building11, company10.getId());
        System.out.println("Employees of " + company1.getName() + ":");
        System.out.println(EmployeeService.getEmployeesWithBuildingCount(company1.getId()));

        //Apartments
        Apartment apartment1 = new Apartment();
        apartment1.setFloor((short) 1);
        apartment1.setApartmentNumber((short) 1);
        apartment1.setApartmentSize(new BigDecimal("65.00"));
        apartment1.setPets(0);
        ApartmentService.createApartment(apartment1, building1.getId());

        Apartment apartment2 = new Apartment();
        apartment2.setFloor((short) 2);
        apartment2.setApartmentNumber((short) 1);
        apartment2.setApartmentSize(new BigDecimal("80.50"));
        apartment2.setPets(2);
        ApartmentService.createApartment(apartment2, building2.getId());

        Apartment apartment3 = new Apartment();
        apartment3.setFloor((short) 1);
        apartment3.setApartmentNumber((short) 1);
        apartment3.setApartmentSize(new BigDecimal("55.00"));
        apartment3.setPets(0);
        ApartmentService.createApartment(apartment3, building3.getId());

        Apartment apartment4 = new Apartment();
        apartment4.setFloor((short) 3);
        apartment4.setApartmentNumber((short) 1);
        apartment4.setApartmentSize(new BigDecimal("70.25"));
        apartment4.setPets(1);
        ApartmentService.createApartment(apartment4, building4.getId());

        Apartment apartment5 = new Apartment();
        apartment5.setFloor((short) 2);
        apartment5.setApartmentNumber((short) 1);
        apartment5.setApartmentSize(new BigDecimal("60.00"));
        apartment5.setPets(1);
        ApartmentService.createApartment(apartment5, building5.getId());

        Apartment apartment6 = new Apartment();
        apartment6.setFloor((short) 4);
        apartment6.setApartmentNumber((short) 1);
        apartment6.setApartmentSize(new BigDecimal("85.00"));
        apartment6.setPets(0);
        ApartmentService.createApartment(apartment6, building6.getId());

        Apartment apartment7 = new Apartment();
        apartment7.setFloor((short) 1);
        apartment7.setApartmentNumber((short) 1);
        apartment7.setApartmentSize(new BigDecimal("50.00"));
        apartment7.setPets(1);
        ApartmentService.createApartment(apartment7, building7.getId());

        Apartment apartment8 = new Apartment();
        apartment8.setFloor((short) 3);
        apartment8.setApartmentNumber((short) 1);
        apartment8.setApartmentSize(new BigDecimal("75.50"));
        apartment8.setPets(0);
        ApartmentService.createApartment(apartment8, building8.getId());

        Apartment apartment9 = new Apartment();
        apartment9.setFloor((short) 2);
        apartment9.setApartmentNumber((short) 1);
        apartment9.setApartmentSize(new BigDecimal("92.00"));
        apartment9.setPets(2);
        ApartmentService.createApartment(apartment9, building9.getId());

        Apartment apartment10 = new Apartment();
        apartment10.setFloor((short) 5);
        apartment10.setApartmentNumber((short) 1);
        apartment10.setApartmentSize(new BigDecimal("105.00"));
        apartment10.setPets(1);
        ApartmentService.createApartment(apartment10, building10.getId());

        Apartment apartment11 = new Apartment();
        apartment11.setFloor((short) 2);
        apartment11.setApartmentNumber((short) 1);
        apartment11.setApartmentSize(new BigDecimal("68.50"));
        apartment11.setPets(0);
        ApartmentService.createApartment(apartment11, building11.getId());

        //Owners
        Owner owner1 = new Owner();
        owner1.setFirstName("Petar");
        owner1.setLastName("Stoyanov");
        OwnerService.createOwner(owner1);

        Owner owner2 = new Owner();
        owner2.setFirstName("Dimitar");
        owner2.setLastName("Kolev");
        OwnerService.createOwner(owner2);

        Owner owner3 = new Owner();
        owner3.setFirstName("Maya");
        owner3.setLastName("Hristova");
        OwnerService.createOwner(owner3);

        Owner owner4 = new Owner();
        owner4.setFirstName("Ivo");
        owner4.setLastName("Andreev");
        OwnerService.createOwner(owner4);

        Owner owner5 = new Owner();
        owner5.setFirstName("Silvia");
        owner5.setLastName("Nedeva");
        OwnerService.createOwner(owner5);

        Owner owner6 = new Owner();
        owner6.setFirstName("Elena");
        owner6.setLastName("Petrova");
        OwnerService.createOwner(owner6);

        Owner owner7 = new Owner();
        owner7.setFirstName("Nikolay");
        owner7.setLastName("Ivanov");
        OwnerService.createOwner(owner7);

        Owner owner8 = new Owner();
        owner8.setFirstName("Viktoria");
        owner8.setLastName("Dimitrova");
        OwnerService.createOwner(owner8);

        Owner owner9 = new Owner();
        owner9.setFirstName("Hristo");
        owner9.setLastName("Vasilev");
        OwnerService.createOwner(owner9);

        Owner owner10 = new Owner();
        owner10.setFirstName("Teodora");
        owner10.setLastName("Marinova");
        OwnerService.createOwner(owner10);

        Owner owner11 = new Owner();
        owner11.setFirstName("Radoslav");
        owner11.setLastName("Georgiev");
        OwnerService.createOwner(owner11);

        ApartmentService.addOwner(apartment1.getId(), owner1.getId());
        ApartmentService.addOwner(apartment1.getId(), owner11.getId());
        ApartmentService.addOwner(apartment2.getId(), owner1.getId());
        ApartmentService.addOwner(apartment3.getId(), owner2.getId());
        ApartmentService.addOwner(apartment4.getId(), owner3.getId());
        ApartmentService.addOwner(apartment5.getId(), owner4.getId());
        ApartmentService.addOwner(apartment6.getId(), owner5.getId());
        ApartmentService.addOwner(apartment7.getId(), owner6.getId());
        ApartmentService.addOwner(apartment8.getId(), owner7.getId());
        ApartmentService.addOwner(apartment9.getId(), owner8.getId());
        ApartmentService.addOwner(apartment10.getId(), owner9.getId());
        ApartmentService.addOwner(apartment11.getId(), owner10.getId());

        System.out.println("Owners of apartment " + apartment1.getApartmentNumber() + ":");
        System.out.println(OwnerService.getOwnersByApartment(apartment1.getId()));

        //Residents
        Resident resident1 = new Resident();
        resident1.setFirstName("Kaloyan");
        resident1.setLastName("Stoyanov");
        resident1.setBirthDate(today.minusYears(5));
        resident1.setUseElevator(true);
        ResidentService.createResident(resident1, apartment1.getId());

        Resident resident2 = new Resident();
        resident2.setFirstName("Anna");
        resident2.setLastName("Stoyanova");
        resident2.setBirthDate(LocalDate.of(1988, 8, 2));
        resident2.setUseElevator(true);
        ResidentService.createResident(resident2, apartment1.getId());

        Resident resident3 = new Resident();
        resident3.setFirstName("Dimitar");
        resident3.setLastName("Kolev");
        resident3.setBirthDate(LocalDate.of(1972, 12, 30));
        resident3.setUseElevator(false);
        ResidentService.createResident(resident3, apartment2.getId());

        Resident resident4 = new Resident();
        resident4.setFirstName("Vesela");
        resident4.setLastName("Koleva");
        resident4.setBirthDate(LocalDate.of(1975, 3, 14));
        resident4.setUseElevator(true);
        ResidentService.createResident(resident4, apartment3.getId());

        Resident resident5 = new Resident();
        resident5.setFirstName("Stefan");
        resident5.setLastName("Hristov");
        resident5.setBirthDate(LocalDate.of(1960, 1, 5));
        resident5.setUseElevator(true);
        ResidentService.createResident(resident5, apartment4.getId());

        Resident resident6 = new Resident();
        resident6.setFirstName("Ralitsa");
        resident6.setLastName("Nikolova");
        resident6.setBirthDate(LocalDate.of(1995, 7, 25));
        resident6.setUseElevator(true);
        ResidentService.createResident(resident6, apartment5.getId());

        Resident resident7 = new Resident();
        resident7.setFirstName("Boris");
        resident7.setLastName("Angelov");
        resident7.setBirthDate(LocalDate.of(1990, 10, 11));
        resident7.setUseElevator(false);
        ResidentService.createResident(resident7, apartment6.getId());

        Resident resident8 = new Resident();
        resident8.setFirstName("Teodora");
        resident8.setLastName("Marinova");
        resident8.setBirthDate(LocalDate.of(2001, 2, 18));
        resident8.setUseElevator(true);
        ResidentService.createResident(resident8, apartment7.getId());

        Resident resident9 = new Resident();
        resident9.setFirstName("Hristo");
        resident9.setLastName("Vasilev");
        resident9.setBirthDate(LocalDate.of(1983, 9, 29));
        resident9.setUseElevator(true);
        ResidentService.createResident(resident9, apartment8.getId());

        Resident resident10 = new Resident();
        resident10.setFirstName("Mila");
        resident10.setLastName("Petrova");
        resident10.setBirthDate(LocalDate.of(1998, 6, 16));
        resident10.setUseElevator(false);
        ResidentService.createResident(resident10, apartment9.getId());

        Resident resident11 = new Resident();
        resident11.setFirstName("Gergana");
        resident11.setLastName("Todorova");
        resident11.setBirthDate(LocalDate.of(1986, 11, 3));
        resident11.setUseElevator(true);
        ResidentService.createResident(resident11, apartment10.getId());

        Resident resident12 = new Resident();
        resident12.setFirstName("Radoslav");
        resident12.setLastName("Georgiev");
        resident12.setBirthDate(LocalDate.of(1992, 4, 21));
        resident12.setUseElevator(true);
        ResidentService.createResident(resident12, apartment11.getId());

        //Fees
        Fees fees1 = new Fees();
        fees1.setPricePerArea(new BigDecimal("1.20"));
        fees1.setElevatorFee(new BigDecimal("5.00"));
        fees1.setPetFee(new BigDecimal("3.00"));
        fees1.setFromDate(LocalDate.of(2026, 1, 1));
        FeeService.addFees(fees1, building1.getId());

        Fees fees2 = new Fees();
        fees2.setPricePerArea(new BigDecimal("1.10"));
        fees2.setElevatorFee(new BigDecimal("4.50"));
        fees2.setPetFee(new BigDecimal("2.50"));
        fees2.setFromDate(LocalDate.of(2026, 1, 1));
        FeeService.addFees(fees2, building2.getId());

        Fees fees3 = new Fees();
        fees3.setPricePerArea(new BigDecimal("1.00"));
        fees3.setElevatorFee(new BigDecimal("4.00"));
        fees3.setPetFee(new BigDecimal("2.00"));
        fees3.setFromDate(LocalDate.of(2026, 1, 1));
        FeeService.addFees(fees3, building3.getId());

        Fees fees4 = new Fees();
        fees4.setPricePerArea(new BigDecimal("1.50"));
        fees4.setElevatorFee(new BigDecimal("6.00"));
        fees4.setPetFee(new BigDecimal("3.50"));
        fees4.setFromDate(LocalDate.of(2026, 1, 1));
        FeeService.addFees(fees4, building4.getId());

        Fees fees5 = new Fees();
        fees5.setPricePerArea(new BigDecimal("0.90"));
        fees5.setElevatorFee(new BigDecimal("3.50"));
        fees5.setPetFee(new BigDecimal("2.00"));
        fees5.setFromDate(LocalDate.of(2026, 1, 1));
        FeeService.addFees(fees5, building5.getId());

        Fees fees6 = new Fees();
        fees6.setPricePerArea(new BigDecimal("1.25"));
        fees6.setElevatorFee(new BigDecimal("5.50"));
        fees6.setPetFee(new BigDecimal("3.00"));
        fees6.setFromDate(LocalDate.of(2026, 1, 1));
        FeeService.addFees(fees6, building6.getId());

        Fees fees7 = new Fees();
        fees7.setPricePerArea(new BigDecimal("1.15"));
        fees7.setElevatorFee(new BigDecimal("4.00"));
        fees7.setPetFee(new BigDecimal("2.50"));
        fees7.setFromDate(LocalDate.of(2026, 1, 1));
        FeeService.addFees(fees7, building7.getId());

        Fees fees8 = new Fees();
        fees8.setPricePerArea(new BigDecimal("1.30"));
        fees8.setElevatorFee(new BigDecimal("5.00"));
        fees8.setPetFee(new BigDecimal("3.25"));
        fees8.setFromDate(LocalDate.of(2026, 1, 1));
        FeeService.addFees(fees8, building8.getId());

        Fees fees9 = new Fees();
        fees9.setPricePerArea(new BigDecimal("1.05"));
        fees9.setElevatorFee(new BigDecimal("4.25"));
        fees9.setPetFee(new BigDecimal("2.75"));
        fees9.setFromDate(LocalDate.of(2026, 1, 1));
        FeeService.addFees(fees9, building9.getId());

        Fees fees10 = new Fees();
        fees10.setPricePerArea(new BigDecimal("1.40"));
        fees10.setElevatorFee(new BigDecimal("5.75"));
        fees10.setPetFee(new BigDecimal("3.50"));
        fees10.setFromDate(LocalDate.of(2026, 1, 1));
        FeeService.addFees(fees10, building10.getId());

        Fees fees11 = new Fees();
        fees11.setPricePerArea(new BigDecimal("1.10"));
        fees11.setElevatorFee(new BigDecimal("4.75"));
        fees11.setPetFee(new BigDecimal("2.25"));
        fees11.setFromDate(LocalDate.of(2026, 1, 1));
        FeeService.addFees(fees11, building11.getId());

        //Fire employee
        System.out.println("\n" + ivan.getFirstName() + " " + ivan.getLastName() + " leaves the company.");
        EmployeeService.fireEmployee(ivan.getId(), company1.getId());
        System.out.println("Employees after the dismissal:");
        System.out.println(EmployeeService.getEmployeesWithBuildingCount(company1.getId()));

        //Payments
        ApartmentFeeDto fee1 = FeeService.getApartmentFees(building1.getId(), today).get(0);
        PaymentService.payFee(fee1.getApartmentId(), fee1.getAmountDue(), today);

        ApartmentFeeDto fee2 = FeeService.getApartmentFees(building2.getId(), today).get(0);
        BigDecimal halfAmount = fee2.getAmountDue().divide(new BigDecimal("2"), 2, RoundingMode.HALF_UP);
        PaymentService.payFee(fee2.getApartmentId(), halfAmount, today);

        ApartmentFeeDto fee3 = FeeService.getApartmentFees(building3.getId(), today).get(0);
        PaymentService.payFee(fee3.getApartmentId(), fee3.getAmountDue(), today);

        ApartmentFeeDto fee4 = FeeService.getApartmentFees(building4.getId(), today).get(0);
        PaymentService.payFee(fee4.getApartmentId(), fee4.getAmountDue(), today);

        ApartmentFeeDto fee5 = FeeService.getApartmentFees(building5.getId(), today).get(0);
        PaymentService.payFee(fee5.getApartmentId(), fee5.getAmountDue(), today);

        ApartmentFeeDto fee6 = FeeService.getApartmentFees(building6.getId(), today).get(0);
        PaymentService.payFee(fee6.getApartmentId(), fee6.getAmountDue(), today);

        ApartmentFeeDto fee7 = FeeService.getApartmentFees(building7.getId(), today).get(0);
        PaymentService.payFee(fee7.getApartmentId(), fee7.getAmountDue(), today);

        ApartmentFeeDto fee8 = FeeService.getApartmentFees(building8.getId(), today).get(0);
        PaymentService.payFee(fee8.getApartmentId(), fee8.getAmountDue(), today);

        ApartmentFeeDto fee9 = FeeService.getApartmentFees(building9.getId(), today).get(0);
        PaymentService.payFee(fee9.getApartmentId(), fee9.getAmountDue(), today);

        ApartmentFeeDto fee10 = FeeService.getApartmentFees(building10.getId(), today).get(0);
        PaymentService.payFee(fee10.getApartmentId(), fee10.getAmountDue(), today);

        ApartmentFeeDto fee11 = FeeService.getApartmentFees(building11.getId(), today).get(0);
        PaymentService.payFee(fee11.getApartmentId(), fee11.getAmountDue(), today);

        System.out.println("Payments are written to payments.txt");

        //Counts
        System.out.println("\nCompanies: " + CompanyService.getCompanies().size());
        System.out.println("Employees: " + EmployeeService.getEmployees().size());
        System.out.println("Buildings: " + BuildingDao.getBuildings().size());
        System.out.println("Apartments: " + ApartmentDao.getApartments().size());
        System.out.println("Owners: " + OwnerService.getOwnersSortedByName().size());
        System.out.println("Residents: " + ResidentService.getResidentsSortedByName().size());
        System.out.println("Fees: " + FeesDao.getAllFees().size());

        //Sorting
        System.out.println("\nEmployees sorted by name:");
        System.out.println(EmployeeService.getEmployeesSortedByName());

        System.out.println("\nEmployees sorted by number of buildings:");
        System.out.println(EmployeeService.getEmployeesSortedByBuildingCount());

        System.out.println("\nOwners sorted by name:");
        System.out.println(OwnerService.getOwnersSortedByName());

        System.out.println("\nResidents sorted by name:");
        System.out.println(ResidentService.getResidentsSortedByName());

        System.out.println("\nResidents sorted by age:");
        System.out.println(ResidentService.getResidentsSortedByAge());

        //Apartments and residents
        System.out.println("\nApartment: " + apartment1.getApartmentNumber());
        System.out.println("Residents: " + ApartmentDao.getApartmentWithResidents(apartment1.getId()).getResidents().size());
        System.out.println("Apartment information: " + ApartmentDao.getApartmentInfo(apartment1.getId()));

        System.out.println("\nApartment: " + apartment2.getApartmentNumber());
        System.out.println("Residents: " + ApartmentDao.getApartmentWithResidents(apartment2.getId()).getResidents().size());
        System.out.println("Apartment information: " + ApartmentDao.getApartmentInfo(apartment2.getId()));

        //Building reports
        System.out.println("\nBuildings assigned to " + maria.getFirstName() + " " + maria.getLastName() + ":");
        System.out.println(BuildingService.getBuildingsByEmployee(maria.getId()));
        System.out.println("Building count: " + BuildingService.countBuildingsByEmployee(maria.getId()));
        System.out.println("Apartments in " + building1.getAddress() + ": " + BuildingService.countApartmentsInBuilding(building1.getId()));
        System.out.println(BuildingService.getApartmentsInBuilding(building1.getId()));
        System.out.println("Residents in " + building1.getAddress() + ": " + ResidentService.countResidentsInBuilding(building1.getId()));
        System.out.println(ResidentService.getResidentsInBuildingSortedByName(building1.getId()));
        System.out.println(ResidentService.getResidentsInBuildingSortedByAge(building1.getId()));

        System.out.println("\nApartments in " + building2.getAddress() + ": " + BuildingService.countApartmentsInBuilding(building2.getId()));
        System.out.println("Residents in " + building2.getAddress() + ": " + ResidentService.countResidentsInBuilding(building2.getId()));
        System.out.println(ResidentService.getResidentsInBuildingSortedByName(building2.getId()));

        //Fees and amounts due
        System.out.println("\nFees for " + building1.getAddress() + ":");
        System.out.println(FeeService.getApartmentFees(building1.getId(), today));
        System.out.println("Amounts due by building:");
        System.out.println(FeeService.getDueByBuildings(company1.getId(), today));
        System.out.println("Amounts due by employee:");
        System.out.println(FeeService.getDueByEmployee(company1.getId(), today));
        System.out.println("Amount due for " + company1.getName() + ":");
        System.out.println(FeeService.getDueByCompany(company1.getId(), today));

        System.out.println("Amount due for " + company2.getName() + ":");
        System.out.println(FeeService.getDueByCompany(company2.getId(), today));

        //Paid amounts
        System.out.println("\nPaid by " + company1.getName() + ":");
        System.out.println(PaymentService.getPaidByCompany(company1.getId()));
        System.out.println("Total paid: " + PaymentService.totalPaid(PaymentService.getPaidByCompany(company1.getId())));

        System.out.println("\nPaid in " + building1.getAddress() + ":");
        System.out.println(PaymentService.getPaidByBuilding(building1.getId()));

        System.out.println("\nPaid for buildings assigned to " + maria.getFirstName() + " " + maria.getLastName() + ":");
        System.out.println(PaymentService.getPaidByEmployee(maria.getId()));

        System.out.println("\nPaid by " + company2.getName() + ":");
        System.out.println(PaymentService.getPaidByCompany(company2.getId()));

        //Company revenue
        System.out.println(PaymentService.getCompaniesByRevenue());

        System.out.println("\nDone.");
    }
}
