package org.informatics.service;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import org.informatics.dao.ApartmentDao;
import org.informatics.dao.BuildingDao;
import org.informatics.data.Apartment;
import org.informatics.data.Building;

import java.util.stream.Collectors;

public class ApartmentService {

    public static void createApartment(Apartment apartment, long buildingId) {
        Building building = BuildingDao.getBuilding(buildingId);
        if (building == null) {
            throw new IllegalArgumentException("Building with id " + buildingId + " not found!");
        }
        if (apartment.getFloor() > building.getNumberOfFloors()) {
            throw new IllegalArgumentException("Floor " + apartment.getFloor()
                    + " is above the number of floors of the building (" + building.getNumberOfFloors() + ")!");
        }
        boolean numberTaken = ApartmentDao.getApartmentsByBuilding(buildingId).stream()
                .anyMatch(a -> a.getApartmentNumber() == apartment.getApartmentNumber());
        if (numberTaken) {
            throw new IllegalArgumentException("Apartment number " + apartment.getApartmentNumber()
                    + " already exists in this building!");
        }
        try {
            ApartmentDao.createApartment(apartment, buildingId);
        } catch (ConstraintViolationException e) {
            throw new IllegalArgumentException(e.getConstraintViolations().stream()
                    .map(ConstraintViolation::getMessage).sorted().collect(Collectors.joining("; ")));
        }
    }

    public static void updateApartment(long id, Apartment apartment) {
        try {
            ApartmentDao.updateApartment(id, apartment);
        } catch (ConstraintViolationException e) {
            throw new IllegalArgumentException(e.getConstraintViolations().stream()
                    .map(ConstraintViolation::getMessage).sorted().collect(Collectors.joining("; ")));
        }
    }

    public static void deleteApartment(long id) {

        ApartmentDao.deleteApartment(id);
    }

    public static void addOwner(long apartmentId, long ownerId) {

        ApartmentDao.addOwner(apartmentId, ownerId);
    }

    public static void removeOwner(long apartmentId, long ownerId) {

        ApartmentDao.removeOwner(apartmentId, ownerId);
    }
}