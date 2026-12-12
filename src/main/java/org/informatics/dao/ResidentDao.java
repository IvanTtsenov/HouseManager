package org.informatics.dao;

import org.informatics.config.SessionFactoryUtil;
import org.informatics.data.Apartment;
import org.informatics.data.Resident;
import org.informatics.dto.ResidentDto;

import java.util.List;


public class ResidentDao {

    public static void createResident(Resident resident, long apartmentId) {
        SessionFactoryUtil.getSessionFactory().inTransaction(session -> {
            if (session.find(Apartment.class, apartmentId) == null) {
                throw new IllegalArgumentException("Apartment with id " + apartmentId + " not found");
            }
            resident.setApartment(session.getReference(Apartment.class, apartmentId));
            session.persist(resident);
        });
    }

    public static Resident getResident(long id) {
        return SessionFactoryUtil.getSessionFactory().fromSession(session -> session.find(Resident.class, id));
    }

    public static List<Resident> getResidents() {
        return SessionFactoryUtil.getSessionFactory().fromSession(session ->
                session.createQuery("SELECT r FROM Resident r", Resident.class)
                        .getResultList());
    }

    public static List<Resident> getResidentsSortedByName() {
        return SessionFactoryUtil.getSessionFactory().fromSession(session ->
                session.createQuery("SELECT r FROM Resident r ORDER BY r.firstName, r.lastName", Resident.class)
                        .getResultList());
    }

    public static List<Resident> getResidentsSortedByAge() {
        return SessionFactoryUtil.getSessionFactory().fromSession(session ->
                session.createQuery("SELECT r FROM Resident r ORDER BY r.birthDate DESC", Resident.class)
                        .getResultList());
    }

    public static List<Resident> getResidentsByApartment(long apartmentId) {
        return SessionFactoryUtil.getSessionFactory().fromSession(session ->
                session.createQuery("SELECT r FROM Resident r WHERE r.apartment.id = :apartmentId", Resident.class)
                        .setParameter("apartmentId", apartmentId)
                        .getResultList());
    }

    public static List<Resident> getResidentsByBuilding(long buildingId) {
        return SessionFactoryUtil.getSessionFactory().fromSession(session ->
                session.createQuery("SELECT r FROM Resident r WHERE r.apartment.building.id = :buildingId", Resident.class)
                        .setParameter("buildingId", buildingId)
                        .getResultList());
    }

    public static long countResidentsByBuilding(long buildingId) {
        return SessionFactoryUtil.getSessionFactory().fromSession(session ->
                session.createQuery("SELECT COUNT(r) FROM Resident r WHERE r.apartment.building.id = :buildingId", Long.class)
                        .setParameter("buildingId", buildingId)
                        .getSingleResult());
    }

    public static void updateResident(long id, Resident resident) {
        SessionFactoryUtil.getSessionFactory().inTransaction(session -> {
            Resident existing = session.find(Resident.class, id);
            if (existing == null) {
                throw new IllegalArgumentException("Resident with id " + id + " not found");
            }
            existing.setFirstName(resident.getFirstName());
            existing.setLastName(resident.getLastName());
            existing.setBirthDate(resident.getBirthDate());
            existing.setUseElevator(resident.isUseElevator());
        });
    }

    public static void deleteResident(long id) {
        SessionFactoryUtil.getSessionFactory().inTransaction(session -> {
            Resident existing = session.find(Resident.class, id);
            if (existing == null) {
                throw new IllegalArgumentException("Resident with id " + id + " not found");
            }
            session.remove(existing);
        });
    }

    public static List<ResidentDto> getResidentDtosByBuildingSortedByName(long buildingId) {
        return SessionFactoryUtil.getSessionFactory().fromSession(session ->
                session.createQuery("SELECT new org.informatics.dto.ResidentDto(" +
                                "r.id, r.firstName, r.lastName, r.birthDate, r.useElevator, " +
                                "a.apartmentNumber, b.address) " +
                                "FROM Resident r JOIN r.apartment a JOIN a.building b " +
                                "WHERE b.id = :buildingId " +
                                "ORDER BY r.firstName, r.lastName", ResidentDto.class)
                        .setParameter("buildingId", buildingId)
                        .getResultList());
    }

    public static List<ResidentDto> getResidentDtosByBuildingSortedByAge(long buildingId) {
        return SessionFactoryUtil.getSessionFactory().fromSession(session ->
                session.createQuery("SELECT new org.informatics.dto.ResidentDto(" +
                                "r.id, r.firstName, r.lastName, r.birthDate, r.useElevator, " +
                                "a.apartmentNumber, b.address) " +
                                "FROM Resident r JOIN r.apartment a JOIN a.building b " +
                                "WHERE b.id = :buildingId " +
                                "ORDER BY r.birthDate DESC", ResidentDto.class)
                        .setParameter("buildingId", buildingId)
                        .getResultList());
    }
}
