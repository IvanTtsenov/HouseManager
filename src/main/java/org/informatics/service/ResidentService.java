package org.informatics.service;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import org.informatics.dao.ResidentDao;
import org.informatics.data.Resident;
import org.informatics.dto.ResidentDto;

import java.util.List;
import java.util.stream.Collectors;

public class ResidentService {

    public static void createResident(Resident resident, long apartmentId) {
        try {
            ResidentDao.createResident(resident, apartmentId);
        } catch (ConstraintViolationException e) {
            throw new IllegalArgumentException(e.getConstraintViolations().stream()
                    .map(ConstraintViolation::getMessage).sorted().collect(Collectors.joining("; ")));
        }
    }

    public static void updateResident(long id, Resident resident) {
        try {
            ResidentDao.updateResident(id, resident);
        } catch (ConstraintViolationException e) {
            throw new IllegalArgumentException(e.getConstraintViolations().stream()
                    .map(ConstraintViolation::getMessage).sorted().collect(Collectors.joining("; ")));
        }
    }

    public static void deleteResident(long id) {

        ResidentDao.deleteResident(id);
    }

    public static List<Resident> getResidentsSortedByName() {

        return ResidentDao.getResidentsSortedByName();
    }

    public static List<Resident> getResidentsSortedByAge() {

        return ResidentDao.getResidentsSortedByAge();
    }

    public static List<ResidentDto> getResidentsInBuildingSortedByName(long buildingId) {
        return ResidentDao.getResidentDtosByBuildingSortedByName(buildingId);
    }

    public static List<ResidentDto> getResidentsInBuildingSortedByAge(long buildingId) {
        return ResidentDao.getResidentDtosByBuildingSortedByAge(buildingId);
    }

    public static long countResidentsInBuilding(long buildingId) {
        return ResidentDao.countResidentsByBuilding(buildingId);
    }
}