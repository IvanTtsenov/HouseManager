package org.informatics;

import org.informatics.data.*;
import org.informatics.dto.ApartmentPaidDto;
import org.informatics.service.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Collection;
import java.util.List;
import java.util.Scanner;

public class Main {

    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n========== HOUSE MANAGER ==========");
            System.out.println("1. Companies");
            System.out.println("2. Employees");
            System.out.println("3. Buildings");
            System.out.println("4. Apartments");
            System.out.println("5. Owners");
            System.out.println("6. Residents");
            System.out.println("7. Fees and payments");
            System.out.println("8. Reports");
            System.out.println("0. Exit");

            int choice = readInt("Choose: ");
            switch (choice) {
                case 1 -> companiesMenu();
                case 2 -> employeesMenu();
                case 3 -> buildingsMenu();
                case 4 -> apartmentsMenu();
                case 5 -> ownersMenu();
                case 6 -> residentsMenu();
                case 7 -> feesMenu();
                case 8 -> reportsMenu();
                case 0 -> {
                    System.out.println("Goodbye!");
                    return;
                }
                default -> System.out.println("Invalid choice!");
            }
        }
    }

    // ================= 1. Companies =================

    private static void companiesMenu() {
        while (true) {
            System.out.println("\n--- COMPANIES ---");
            System.out.println("1. Create a company");
            System.out.println("2. Show all companies");
            System.out.println("3. Show a company by id");
            System.out.println("4. Update a company");
            System.out.println("5. Delete a company");
            System.out.println("0. Back");

            int choice = readInt("Choose: ");
            if (choice == 0) {
                return;
            }
            try {
                switch (choice) {
                    case 1 -> {
                        Company company = new Company();
                        company.setName(readText("Name: "));
                        CompanyService.createCompany(company);
                        System.out.println("Company created with id " + company.getId());
                    }
                    case 2 -> printList(CompanyService.getCompanies());
                    case 3 -> System.out.println(CompanyService.getCompany(readLong("Company id: ")));
                    case 4 -> {
                        long id = readLong("Company id: ");
                        Company company = new Company();
                        company.setName(readText("New name: "));
                        CompanyService.updateCompany(id, company);
                        System.out.println("Company updated.");
                    }
                    case 5 -> {
                        CompanyService.deleteCompany(readLong("Company id: "));
                        System.out.println("Company deleted.");
                    }
                    default -> System.out.println("Invalid choice!");
                }
            } catch (RuntimeException e) {
                printError(e);
            }
        }
    }

    // ================= 2. Employees =================

    private static void employeesMenu() {
        while (true) {
            System.out.println("\n--- EMPLOYEES ---");
            System.out.println("1. Hire an employee");
            System.out.println("2. Show all employees");
            System.out.println("3. Show the employees of a company");
            System.out.println("4. Update an employee");
            System.out.println("5. Dismiss an employee (his buildings go to the others)");
            System.out.println("6. Employees sorted by name");
            System.out.println("7. Employees sorted by number of buildings");
            System.out.println("8. Employees of a company with their number of buildings");
            System.out.println("0. Back");

            int choice = readInt("Choose: ");
            if (choice == 0) {
                return;
            }
            try {
                switch (choice) {
                    case 1 -> {
                        long companyId = readLong("Company id: ");
                        Employee employee = readEmployee();
                        EmployeeService.createEmployee(employee, companyId);
                        System.out.println("Employee created with id " + employee.getId());
                    }
                    case 2 -> printList(EmployeeService.getEmployees());
                    case 3 -> printList(EmployeeService.getEmployeesByCompany(readLong("Company id: ")));
                    case 4 -> {
                        long id = readLong("Employee id: ");
                        EmployeeService.updateEmployee(id, readEmployee());
                        System.out.println("Employee updated.");
                    }
                    case 5 -> {
                        long employeeId = readLong("Employee id: ");
                        long companyId = readLong("Company id of the employee: ");
                        EmployeeService.fireEmployee(employeeId, companyId);
                        System.out.println("Employee dismissed, his buildings were given to the others.");
                    }
                    case 6 -> printList(EmployeeService.getEmployeesSortedByName());
                    case 7 -> printList(EmployeeService.getEmployeesSortedByBuildingCount());
                    case 8 -> printList(EmployeeService.getEmployeesWithBuildingCount(readLong("Company id: ")));
                    default -> System.out.println("Invalid choice!");
                }
            } catch (RuntimeException e) {
                printError(e);
            }
        }
    }

    // ================= 3. Buildings =================

    private static void buildingsMenu() {
        while (true) {
            System.out.println("\n--- BUILDINGS ---");
            System.out.println("1. Add a building (goes to the employee with the fewest buildings)");
            System.out.println("2. Update a building");
            System.out.println("3. Delete a building");
            System.out.println("4. Show the buildings of a company");
            System.out.println("5. Show the buildings of an employee");
            System.out.println("0. Back");

            int choice = readInt("Choose: ");
            if (choice == 0) {
                return;
            }
            try {
                switch (choice) {
                    case 1 -> {
                        long companyId = readLong("Company id: ");
                        Building building = readBuilding();
                        BuildingService.addBuilding(building, companyId);
                        System.out.println("Building created with id " + building.getId());
                    }
                    case 2 -> {
                        long id = readLong("Building id: ");
                        BuildingService.updateBuilding(id, readBuilding());
                        System.out.println("Building updated.");
                    }
                    case 3 -> {
                        BuildingService.deleteBuilding(readLong("Building id: "));
                        System.out.println("Building deleted.");
                    }
                    case 4 -> printList(BuildingService.getBuildingsByCompany(readLong("Company id: ")));
                    case 5 -> printList(BuildingService.getBuildingsByEmployee(readLong("Employee id: ")));
                    default -> System.out.println("Invalid choice!");
                }
            } catch (RuntimeException e) {
                printError(e);
            }
        }
    }

    // ================= 4. Apartments =================

    private static void apartmentsMenu() {
        while (true) {
            System.out.println("\n--- APARTMENTS ---");
            System.out.println("1. Create an apartment");
            System.out.println("2. Update an apartment");
            System.out.println("3. Delete an apartment");
            System.out.println("4. Add an owner to an apartment");
            System.out.println("5. Remove an owner from an apartment");
            System.out.println("6. Show the apartments of a building");
            System.out.println("0. Back");

            int choice = readInt("Choose: ");
            if (choice == 0) {
                return;
            }
            try {
                switch (choice) {
                    case 1 -> {
                        long buildingId = readLong("Building id: ");
                        Apartment apartment = readApartment();
                        ApartmentService.createApartment(apartment, buildingId);
                        System.out.println("Apartment created with id " + apartment.getId());
                    }
                    case 2 -> {
                        long id = readLong("Apartment id: ");
                        ApartmentService.updateApartment(id, readApartment());
                        System.out.println("Apartment updated.");
                    }
                    case 3 -> {
                        ApartmentService.deleteApartment(readLong("Apartment id: "));
                        System.out.println("Apartment deleted.");
                    }
                    case 4 -> {
                        long apartmentId = readLong("Apartment id: ");
                        long ownerId = readLong("Owner id: ");
                        ApartmentService.addOwner(apartmentId, ownerId);
                        System.out.println("Owner added to the apartment.");
                    }
                    case 5 -> {
                        long apartmentId = readLong("Apartment id: ");
                        long ownerId = readLong("Owner id: ");
                        ApartmentService.removeOwner(apartmentId, ownerId);
                        System.out.println("Owner removed from the apartment.");
                    }
                    case 6 -> printList(BuildingService.getApartmentsInBuilding(readLong("Building id: ")));
                    default -> System.out.println("Invalid choice!");
                }
            } catch (RuntimeException e) {
                printError(e);
            }
        }
    }

    // ================= 5. Owners =================

    private static void ownersMenu() {
        while (true) {
            System.out.println("\n--- OWNERS ---");
            System.out.println("1. Create an owner");
            System.out.println("2. Update an owner");
            System.out.println("3. Delete an owner");
            System.out.println("4. Show all owners sorted by name");
            System.out.println("5. Show the owners of an apartment");
            System.out.println("0. Back");

            int choice = readInt("Choose: ");
            if (choice == 0) {
                return;
            }
            try {
                switch (choice) {
                    case 1 -> {
                        Owner owner = readOwner();
                        OwnerService.createOwner(owner);
                        System.out.println("Owner created with id " + owner.getId());
                    }
                    case 2 -> {
                        long id = readLong("Owner id: ");
                        OwnerService.updateOwner(id, readOwner());
                        System.out.println("Owner updated.");
                    }
                    case 3 -> {
                        OwnerService.deleteOwner(readLong("Owner id: "));
                        System.out.println("Owner deleted.");
                    }
                    case 4 -> printList(OwnerService.getOwnersSortedByName());
                    case 5 -> printList(OwnerService.getOwnersByApartment(readLong("Apartment id: ")));
                    default -> System.out.println("Invalid choice!");
                }
            } catch (RuntimeException e) {
                printError(e);
            }
        }
    }

    // ================= 6. Residents =================

    private static void residentsMenu() {
        while (true) {
            System.out.println("\n--- RESIDENTS ---");
            System.out.println("1. Create a resident");
            System.out.println("2. Update a resident");
            System.out.println("3. Delete a resident");
            System.out.println("4. Show all residents sorted by name");
            System.out.println("5. Show all residents sorted by age (youngest first)");
            System.out.println("0. Back");

            int choice = readInt("Choose: ");
            if (choice == 0) {
                return;
            }
            try {
                switch (choice) {
                    case 1 -> {
                        long apartmentId = readLong("Apartment id: ");
                        Resident resident = readResident();
                        ResidentService.createResident(resident, apartmentId);
                        System.out.println("Resident created with id " + resident.getId());
                    }
                    case 2 -> {
                        long id = readLong("Resident id: ");
                        ResidentService.updateResident(id, readResident());
                        System.out.println("Resident updated.");
                    }
                    case 3 -> {
                        ResidentService.deleteResident(readLong("Resident id: "));
                        System.out.println("Resident deleted.");
                    }
                    case 4 -> printList(ResidentService.getResidentsSortedByName());
                    case 5 -> printList(ResidentService.getResidentsSortedByAge());
                    default -> System.out.println("Invalid choice!");
                }
            } catch (RuntimeException e) {
                printError(e);
            }
        }
    }

    // ================= 7. Fees and payments =================

    private static void feesMenu() {
        while (true) {
            System.out.println("\n--- FEES AND PAYMENTS ---");
            System.out.println("1. Enter the fees of a building");
            System.out.println("2. Update fees");
            System.out.println("3. Delete fees");
            System.out.println("4. Show the monthly fee of every apartment in a building (today's tariff)");
            System.out.println("5. Pay a fee");
            System.out.println("0. Back");

            int choice = readInt("Choose: ");
            if (choice == 0) {
                return;
            }
            try {
                switch (choice) {
                    case 1 -> {
                        long buildingId = readLong("Building id: ");
                        Fees fees = readFees();
                        FeeService.addFees(fees, buildingId);
                        System.out.println("Fees created with id " + fees.getId());
                    }
                    case 2 -> {
                        long id = readLong("Fees id: ");
                        FeeService.updateFees(id, readFees());
                        System.out.println("Fees updated.");
                    }
                    case 3 -> {
                        FeeService.deleteFees(readLong("Fees id: "));
                        System.out.println("Fees deleted.");
                    }
                    case 4 -> printList(FeeService.getApartmentFees(readLong("Building id: "), LocalDate.now()));
                    case 5 -> {
                        long apartmentId = readLong("Apartment id: ");
                        BigDecimal amount = readDecimal("Amount: ");
                        PaymentService.payFee(apartmentId, amount, LocalDate.now());
                        System.out.println("Payment saved and written to payments.txt");
                    }
                    default -> System.out.println("Invalid choice!");
                }
            } catch (RuntimeException e) {
                printError(e);
            }
        }
    }

    // ================= 8. Reports =================

    private static void reportsMenu() {
        while (true) {
            System.out.println("\n--- REPORTS ---");
            System.out.println("1. Companies by revenue (collected fees)");
            System.out.println("2. Buildings of an employee");
            System.out.println("3. Apartments in a building");
            System.out.println("4. Residents in a building, sorted by name");
            System.out.println("5. Residents in a building, sorted by age (youngest first)");
            System.out.println("6. Amounts due for every company");
            System.out.println("7. Amounts due for every building of a company");
            System.out.println("8. Amounts due for every employee of a company");
            System.out.println("9. Amounts paid by a company");
            System.out.println("10. Amounts paid for a building");
            System.out.println("11. Amounts paid for the buildings of an employee");
            System.out.println("0. Back");

            int choice = readInt("Choose: ");
            if (choice == 0) {
                return;
            }
            LocalDate today = LocalDate.now();
            try {
                switch (choice) {
                    case 1 -> printList(PaymentService.getCompaniesByRevenue());
                    case 2 -> {
                        long employeeId = readLong("Employee id: ");
                        System.out.println("Number of buildings: " + BuildingService.countBuildingsByEmployee(employeeId));
                        printList(BuildingService.getBuildingsByEmployee(employeeId));
                    }
                    case 3 -> {
                        long buildingId = readLong("Building id: ");
                        System.out.println("Number of apartments: " + BuildingService.countApartmentsInBuilding(buildingId));
                        printList(BuildingService.getApartmentsInBuilding(buildingId));
                    }
                    case 4 -> {
                        long buildingId = readLong("Building id: ");
                        System.out.println("Number of residents: " + ResidentService.countResidentsInBuilding(buildingId));
                        printList(ResidentService.getResidentsInBuildingSortedByName(buildingId));
                    }
                    case 5 -> {
                        long buildingId = readLong("Building id: ");
                        System.out.println("Number of residents: " + ResidentService.countResidentsInBuilding(buildingId));
                        printList(ResidentService.getResidentsInBuildingSortedByAge(buildingId));
                    }
                    case 6 -> {
                        for (Company company : CompanyService.getCompanies()) {
                            try {
                                System.out.println(FeeService.getDueByCompany(company.getId(), today));
                            } catch (RuntimeException e) {
                                System.out.print(company.getName() + ": ");
                                printError(e);
                            }
                        }
                    }
                    case 7 -> printList(FeeService.getDueByBuildings(readLong("Company id: "), today));
                    case 8 -> printList(FeeService.getDueByEmployee(readLong("Company id: "), today));
                    case 9 -> printPaid(PaymentService.getPaidByCompany(readLong("Company id: ")));
                    case 10 -> printPaid(PaymentService.getPaidByBuilding(readLong("Building id: ")));
                    case 11 -> printPaid(PaymentService.getPaidByEmployee(readLong("Employee id: ")));
                    default -> System.out.println("Invalid choice!");
                }
            } catch (RuntimeException e) {
                printError(e);
            }
        }
    }

    // ================= reading the data of an entity =================

    private static Employee readEmployee() {
        Employee employee = new Employee();
        employee.setFirstName(readText("First name: "));
        employee.setLastName(readText("Last name: "));
        employee.setHireDate(readDate("Hire date (yyyy-mm-dd): "));
        return employee;
    }

    private static Building readBuilding() {
        Building building = new Building();
        building.setAddress(readText("Address: "));
        building.setNumberOfFloors((short) readInt("Number of floors: "));
        building.setBuiltArea(readDecimal("Built area: "));
        building.setCommonArea(readDecimal("Common area: "));
        return building;
    }

    private static Apartment readApartment() {
        Apartment apartment = new Apartment();
        apartment.setFloor((short) readInt("Floor: "));
        apartment.setApartmentNumber((short) readInt("Apartment number: "));
        apartment.setApartmentSize(readDecimal("Size (sq.m): "));
        apartment.setPets(readInt("Number of pets: "));
        return apartment;
    }

    private static Owner readOwner() {
        Owner owner = new Owner();
        owner.setFirstName(readText("First name: "));
        owner.setLastName(readText("Last name: "));
        return owner;
    }

    private static Resident readResident() {
        Resident resident = new Resident();
        resident.setFirstName(readText("First name: "));
        resident.setLastName(readText("Last name: "));
        resident.setBirthDate(readDate("Birth date (yyyy-mm-dd): "));
        resident.setUseElevator(readYesNo("Uses the elevator (y/n): "));
        return resident;
    }

    private static Fees readFees() {
        Fees fees = new Fees();
        fees.setPricePerArea(readDecimal("Price per sq.m: "));
        fees.setElevatorFee(readDecimal("Elevator fee per resident over 7: "));
        fees.setPetFee(readDecimal("Fee per pet: "));
        fees.setFromDate(readDate("Valid from (yyyy-mm-dd): "));
        return fees;
    }

    // ================= reading from the console =================

    private static String readText(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    private static int readInt(String prompt) {
        while (true) {
            try {
                return Integer.parseInt(readText(prompt));
            } catch (NumberFormatException e) {
                System.out.println("Please enter a whole number!");
            }
        }
    }

    private static long readLong(String prompt) {
        while (true) {
            try {
                return Long.parseLong(readText(prompt));
            } catch (NumberFormatException e) {
                System.out.println("Please enter a whole number!");
            }
        }
    }

    private static BigDecimal readDecimal(String prompt) {
        while (true) {
            try {
                return new BigDecimal(readText(prompt));
            } catch (NumberFormatException e) {
                System.out.println("Please enter a number, for example 12.50!");
            }
        }
    }

    private static LocalDate readDate(String prompt) {
        while (true) {
            try {
                return LocalDate.parse(readText(prompt));
            } catch (DateTimeParseException e) {
                System.out.println("Please enter the date as yyyy-mm-dd, for example 2020-01-31!");
            }
        }
    }

    private static boolean readYesNo(String prompt) {
        while (true) {
            String answer = readText(prompt).toLowerCase();
            if (answer.equals("y") || answer.equals("yes")) {
                return true;
            }
            if (answer.equals("n") || answer.equals("no")) {
                return false;
            }
            System.out.println("Please answer y or n!");
        }
    }

    // ================= printing =================

    private static void printList(Collection<?> items) {
        System.out.println("Found: " + items.size());
        items.forEach(item -> System.out.println("  " + item));
    }

    private static void printPaid(List<ApartmentPaidDto> paid) {
        System.out.println("Total paid: " + PaymentService.totalPaid(paid));
        printList(paid);
    }

    private static void printError(RuntimeException e) {
        System.out.println("Error: " + (e.getMessage() != null ? e.getMessage() : e.getClass().getSimpleName()));
    }
}
