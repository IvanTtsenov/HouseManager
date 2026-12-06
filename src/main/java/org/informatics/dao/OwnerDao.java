package org.informatics.dao;

import org.informatics.config.SessionFactoryUtil;
import org.informatics.data.Apartment;
import org.informatics.data.Owner;

import java.util.ArrayList;
import java.util.List;


public class OwnerDao {

    public static void createOwner(Owner owner) {
        SessionFactoryUtil.getSessionFactory().inTransaction(session -> session.persist(owner));
    }

    public static Owner getOwner(long id) {
        return SessionFactoryUtil.getSessionFactory().fromSession(session -> session.find(Owner.class, id));
    }

    public static List<Owner> getOwners() {
        return SessionFactoryUtil.getSessionFactory().fromSession(session ->
                session.createQuery("SELECT o FROM Owner o", Owner.class)
                        .getResultList());
    }

    public static List<Owner> getOwnersByApartment(long apartmentId) {
        return SessionFactoryUtil.getSessionFactory().fromSession(session ->
                session.createQuery("SELECT o FROM Apartment a JOIN a.owners o WHERE a.id = :apartmentId", Owner.class)
                        .setParameter("apartmentId", apartmentId)
                        .getResultList());
    }

    public static List<Owner> getOwnersSortedByName() {
        return SessionFactoryUtil.getSessionFactory().fromSession(session ->
                session.createQuery("SELECT o FROM Owner o ORDER BY o.firstName, o.lastName", Owner.class)
                        .getResultList());
    }

    public static void updateOwner(long id, Owner owner) {
        SessionFactoryUtil.getSessionFactory().inTransaction(session -> {
            Owner existing = session.find(Owner.class, id);
            if (existing == null) {
                throw new IllegalArgumentException("Owner with id " + id + " not found");
            }
            existing.setFirstName(owner.getFirstName());
            existing.setLastName(owner.getLastName());
        });
    }

    public static void deleteOwner(long id) {
        SessionFactoryUtil.getSessionFactory().inTransaction(session -> {
            Owner existing = session.find(Owner.class, id);
            if (existing == null) {
                throw new IllegalArgumentException("Owner with id " + id + " not found");
            }
            for (Apartment apartment : new ArrayList<>(existing.getApartments())) {
                apartment.getOwners().remove(existing);
            }
            session.remove(existing);
        });
    }
}
