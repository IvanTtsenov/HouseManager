package org.informatics.dao;

import org.informatics.config.SessionFactoryUtil;
import org.informatics.data.Apartment;
import org.informatics.data.Building;
import org.informatics.data.Owner;

import org.informatics.dto.ApartmentInfoDto;
import org.informatics.dto.ApartmentPaidDto;
import org.informatics.dto.DueAmountDto;

import java.math.BigDecimal;
import java.util.List;


public class ApartmentDao {

    public static void createApartment(Apartment apartment, long buildingId) {
        SessionFactoryUtil.getSessionFactory().inTransaction(session -> {
            if (session.find(Building.class, buildingId) == null) {
                throw new IllegalArgumentException("Building with id " + buildingId + " not found");
            }
            apartment.setBuilding(session.getReference(Building.class, buildingId));
            session.persist(apartment);
        });
    }

    public static Apartment getApartment(long id) {
        return SessionFactoryUtil.getSessionFactory().fromSession(session -> session.find(Apartment.class, id));
    }

    public static List<Apartment> getApartments() {
        return SessionFactoryUtil.getSessionFactory().fromSession(session ->
                session.createQuery("SELECT a FROM Apartment a", Apartment.class)
                        .getResultList());
    }

    public static List<Apartment> getApartmentsByBuilding(long buildingId) {
        return SessionFactoryUtil.getSessionFactory().fromSession(session ->
                session.createQuery("SELECT a FROM Apartment a WHERE a.building.id = :buildingId " +
                                "ORDER BY a.floor, a.apartmentNumber", Apartment.class)
                        .setParameter("buildingId", buildingId)
                        .getResultList());
    }

    public static List<Apartment> getApartmentsByBuildingWithResidents(long buildingId) {
        return SessionFactoryUtil.getSessionFactory().fromSession(session ->
                session.createQuery("SELECT DISTINCT a FROM Apartment a " +
                                "LEFT JOIN FETCH a.residents " +
                                "WHERE a.building.id = :buildingId " +
                                "ORDER BY a.floor, a.apartmentNumber", Apartment.class)
                        .setParameter("buildingId", buildingId)
                        .getResultList());
    }

    public static Apartment getApartmentWithResidents(long id) {
        return SessionFactoryUtil.getSessionFactory().fromSession(session ->
                session.createQuery("SELECT a FROM Apartment a " +
                                "LEFT JOIN FETCH a.residents " +
                                "WHERE a.id = :id", Apartment.class)
                        .setParameter("id", id)
                        .getSingleResultOrNull());
    }

    public static long countApartmentsByBuilding(long buildingId) {
        return SessionFactoryUtil.getSessionFactory().fromSession(session ->
                session.createQuery("SELECT COUNT(a) FROM Apartment a WHERE a.building.id = :buildingId", Long.class)
                        .setParameter("buildingId", buildingId)
                        .getSingleResult());
    }

    public static void updateApartment(long id, Apartment apartment) {
        SessionFactoryUtil.getSessionFactory().inTransaction(session -> {
            Apartment existing = session.find(Apartment.class, id);
            if (existing == null) {
                throw new IllegalArgumentException("Apartment with id " + id + " not found");
            }
            existing.setFloor(apartment.getFloor());
            existing.setApartmentNumber(apartment.getApartmentNumber());
            existing.setApartmentSize(apartment.getApartmentSize());
            existing.setPets(apartment.getPets());
        });
    }

    public static void addOwner(long apartmentId, long ownerId) {
        SessionFactoryUtil.getSessionFactory().inTransaction(session -> {
            Apartment apartment = session.find(Apartment.class, apartmentId);
            if (apartment == null) {
                throw new IllegalArgumentException("Apartment with id " + apartmentId + " not found");
            }
            Owner owner = session.find(Owner.class, ownerId);
            if (owner == null) {
                throw new IllegalArgumentException("Owner with id " + ownerId + " not found");
            }
            apartment.getOwners().add(owner);
        });
    }

    public static void removeOwner(long apartmentId, long ownerId) {
        SessionFactoryUtil.getSessionFactory().inTransaction(session -> {
            Apartment apartment = session.find(Apartment.class, apartmentId);
            if (apartment == null) {
                throw new IllegalArgumentException("Apartment with id " + apartmentId + " not found");
            }
            Owner owner = session.find(Owner.class, ownerId);
            if (owner == null) {
                throw new IllegalArgumentException("Owner with id " + ownerId + " not found");
            }
            apartment.getOwners().remove(owner);
        });
    }

    public static void deleteApartment(long id) {
        SessionFactoryUtil.getSessionFactory().inTransaction(session -> {
            Apartment existing = session.find(Apartment.class, id);
            if (existing == null) {
                throw new IllegalArgumentException("Apartment with id " + id + " not found");
            }
            session.remove(existing);
        });
    }


    public static ApartmentInfoDto getApartmentInfo(long apartmentId) {
        return SessionFactoryUtil.getSessionFactory().fromSession(session ->
                session.createQuery("SELECT new org.informatics.dto.ApartmentInfoDto(" +
                                "a.id, a.apartmentNumber, b.id, b.address, e.id, e.firstName, e.lastName, c.id, c.name) " +
                                "FROM Apartment a JOIN a.building b JOIN b.employee e JOIN b.company c " +
                                "WHERE a.id = :apartmentId", ApartmentInfoDto.class)
                        .setParameter("apartmentId", apartmentId)
                        .getSingleResultOrNull());
    }

    public static void addPayment(long apartmentId, BigDecimal amount) {
        SessionFactoryUtil.getSessionFactory().inTransaction(session -> {
            Apartment apartment = session.find(Apartment.class, apartmentId);
            if (apartment == null) {
                throw new IllegalArgumentException("Apartment with id " + apartmentId + " not found");
            }
            apartment.setTotalPaid(apartment.getTotalPaid().add(amount));
        });
    }

    public static List<DueAmountDto> getRevenueByCompany() {
        return SessionFactoryUtil.getSessionFactory().fromSession(session ->
                session.createQuery("SELECT new org.informatics.dto.DueAmountDto(c.id, c.name, SUM(a.totalPaid)) " +
                                "FROM Apartment a JOIN a.building b JOIN b.company c " +
                                "GROUP BY c.id, c.name ORDER BY SUM(a.totalPaid) DESC", DueAmountDto.class)
                        .getResultList());
    }

    public static List<ApartmentPaidDto> getPaidApartmentsByCompany(long companyId) {
        return getPaidApartments("b.company.id", companyId);
    }

    public static List<ApartmentPaidDto> getPaidApartmentsByBuilding(long buildingId) {
        return getPaidApartments("b.id", buildingId);
    }

    public static List<ApartmentPaidDto> getPaidApartmentsByEmployee(long employeeId) {
        return getPaidApartments("b.employee.id", employeeId);
    }

    private static List<ApartmentPaidDto> getPaidApartments(String field, long id) {
        return SessionFactoryUtil.getSessionFactory().fromSession(session ->
                session.createQuery("SELECT new org.informatics.dto.ApartmentPaidDto(a.id, a.apartmentNumber, b.address, a.totalPaid) " +
                                "FROM Apartment a JOIN a.building b WHERE " + field + " = :id AND a.totalPaid > 0 " +
                                "ORDER BY b.address, a.apartmentNumber", ApartmentPaidDto.class)
                        .setParameter("id", id)
                        .getResultList());
    }
}