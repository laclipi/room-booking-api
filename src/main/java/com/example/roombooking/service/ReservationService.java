
package com.example.roombooking.service;

import java.util.HashMap;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.example.roombooking.dto.ReservationRequest;
import com.example.roombooking.dto.ReservationResponse;
import com.example.roombooking.exception.InvalidReservationException;
import com.example.roombooking.exception.ReservationConflictException;
import com.example.roombooking.exception.ReservationNotFoundException;
import com.example.roombooking.model.Reservation;

@Service
public class ReservationService {

    private final Map<Long, Reservation> reservations = new HashMap<>();

    private ReservationResponse mapToResponse(Reservation reservation) {
        ReservationResponse response = new ReservationResponse();
        response.setId(reservation.getId());
        response.setRoomName(reservation.getRoomName());
        response.setReservedBy(reservation.getReservedBy());
        response.setStartDateTime(reservation.getStartDateTime());
        response.setEndDateTime(reservation.getEndDateTime());

        return response;
    }

    private Long nextId = 1L;

    public ReservationResponse createReservation(ReservationRequest request) {

        validateDateRange(request);
        validateNoOverlap(request);

        Reservation reservation = new Reservation();
        reservation.setId(nextId++);
        reservation.setRoomName(request.getRoomName());
        reservation.setReservedBy(request.getReservedBy());
        reservation.setStartDateTime(request.getStartDateTime());
        reservation.setEndDateTime(request.getEndDateTime());

        reservations.put(reservation.getId(), reservation);

        return mapToResponse(reservation);
    }

    public ReservationResponse getReservationById(Long id) {
        Reservation reservation = reservations.get(id);
        if (reservation == null) {
            throw new ReservationNotFoundException("Reservation not found with id: " + id);
        }
        return mapToResponse(reservation);
    }

    private void validateNoOverlap(ReservationRequest request) {

        for (Reservation existing : reservations.values()) {

            // Aquí comprobaremos si es la misma sala y si existe solapamiento
            if (existing.getRoomName().equalsIgnoreCase(request.getRoomName())
                    && request.getStartDateTime().isBefore(existing.getEndDateTime())
                    && request.getEndDateTime().isAfter(existing.getStartDateTime())) {
                throw new ReservationConflictException(
                        "Reservation overlaps with an existing reservation");

            }
        }
    }

    private void validateDateRange(ReservationRequest request) {

        if (!request.getStartDateTime().isBefore(request.getEndDateTime())) {
            throw new InvalidReservationException("Start date must be before end date");
        }
    }

}
