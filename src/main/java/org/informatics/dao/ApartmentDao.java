package org.informatics.dao;

import org.informatics.config.SessionFactoryUtil;
import org.informatics.data.Apartment;
import org.informatics.data.Building;
import org.informatics.data.Owner;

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

    /**
     * Apartments of a building with their residents already loaded,
     * so they can be used after the session is closed (e.g. to calculate fees).
     */
    public static List<Apartment> getApartmentsByBuildingWithResidents(long buildingId) {
        return SessionFactoryUtil.getSessionFactory().fromSession(session ->
                session.createQuery("SELECT DISTINCT a FROM Apartment a " +
                                "LEFT JOIN FETCH a.residents " +
                                "WHERE a.building.id = :buildingId " +
                                "ORDER BY a.floor, a.apartmentNumber", Apartment.class)
                        .setParameter("buildingId", buildingId)
                        .getResultList());
    }

    /** One apartment with its residents already loaded, or null if it does not exist. */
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
}
