package org.informatics.service;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import org.informatics.dao.OwnerDao;
import org.informatics.data.Owner;

import java.util.List;
import java.util.stream.Collectors;

public class OwnerService {

    public static void createOwner(Owner owner) {
        try {
            OwnerDao.createOwner(owner);
        } catch (ConstraintViolationException e) {
            throw new IllegalArgumentException(e.getConstraintViolations().stream()
                    .map(ConstraintViolation::getMessage).sorted().collect(Collectors.joining("; ")));
        }
    }

    public static void updateOwner(long id, Owner owner) {
        try {
            OwnerDao.updateOwner(id, owner);
        } catch (ConstraintViolationException e) {
            throw new IllegalArgumentException(e.getConstraintViolations().stream()
                    .map(ConstraintViolation::getMessage).sorted().collect(Collectors.joining("; ")));
        }
    }

    public static void deleteOwner(long id) {

        OwnerDao.deleteOwner(id);
    }

    public static List<Owner> getOwnersSortedByName() {

        return OwnerDao.getOwnersSortedByName();
    }

    public static List<Owner> getOwnersByApartment(long apartmentId) {
        return OwnerDao.getOwnersByApartment(apartmentId);
    }
}