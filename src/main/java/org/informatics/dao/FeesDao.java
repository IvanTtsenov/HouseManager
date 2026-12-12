package org.informatics.dao;

import org.informatics.config.SessionFactoryUtil;
import org.informatics.data.Building;
import org.informatics.data.Fees;

import java.time.LocalDate;
import java.util.List;


public class FeesDao {

    public static void createFees(Fees fees, long buildingId) {
        SessionFactoryUtil.getSessionFactory().inTransaction(session -> {
            if (session.find(Building.class, buildingId) == null) {
                throw new IllegalArgumentException("Building with id " + buildingId + " not found");
            }
            fees.setBuilding(session.getReference(Building.class, buildingId));
            session.persist(fees);
        });
    }

    public static Fees getFees(long id) {
        return SessionFactoryUtil.getSessionFactory().fromSession(session -> session.find(Fees.class, id));
    }

    public static List<Fees> getAllFees() {
        return SessionFactoryUtil.getSessionFactory().fromSession(session ->
                session.createQuery("SELECT f FROM Fees f", Fees.class)
                        .getResultList());
    }

    public static List<Fees> getFeesByBuilding(long buildingId) {
        return SessionFactoryUtil.getSessionFactory().fromSession(session ->
                session.createQuery("SELECT f FROM Fees f WHERE f.building.id = :buildingId " +
                                "ORDER BY f.fromDate DESC", Fees.class)
                        .setParameter("buildingId", buildingId)
                        .getResultList());
    }

    public static void updateFees(long id, Fees fees) {
        SessionFactoryUtil.getSessionFactory().inTransaction(session -> {
            Fees existing = session.find(Fees.class, id);
            if (existing == null) {
                throw new IllegalArgumentException("Fees with id " + id + " not found");
            }
            existing.setPricePerArea(fees.getPricePerArea());
            existing.setElevatorFee(fees.getElevatorFee());
            existing.setPetFee(fees.getPetFee());
            existing.setFromDate(fees.getFromDate());
        });
    }

    public static void deleteFees(long id) {
        SessionFactoryUtil.getSessionFactory().inTransaction(session -> {
            Fees existing = session.find(Fees.class, id);
            if (existing == null) {
                throw new IllegalArgumentException("Fees with id " + id + " not found");
            }
            session.remove(existing);
        });
    }

    public static Fees getFeesValidOn(long buildingId, LocalDate date) {
        return SessionFactoryUtil.getSessionFactory().fromSession(session ->
                session.createQuery("SELECT f FROM Fees f WHERE f.building.id = :buildingId " +
                                "AND f.fromDate <= :date ORDER BY f.fromDate DESC", Fees.class)
                        .setParameter("buildingId", buildingId)
                        .setParameter("date", date)
                        .setMaxResults(1)
                        .getSingleResultOrNull());
    }
}
