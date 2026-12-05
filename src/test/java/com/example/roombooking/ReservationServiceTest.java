package com.example.roombooking;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.Test;

import com.example.roombooking.dto.ReservationRequest;
import com.example.roombooking.dto.ReservationResponse;
import com.example.roombooking.exception.InvalidReservationException;
import com.example.roombooking.exception.ReservationConflictException;
import com.example.roombooking.service.ReservationService;

class ReservationServiceTest {

    @Test
    void shouldCreateReservationSuccessfully() {

        // Arrange: preparamos los datos
        ReservationService service = new ReservationService();

        ReservationRequest request = new ReservationRequest();
        request.setRoomName("Sala A");
        request.setReservedBy("Laura");
        request.setStartDateTime(LocalDateTime.of(2026, 12, 10, 10, 0));
        request.setEndDateTime(LocalDateTime.of(2026, 12, 10, 11, 0));

        // Act: ejecutamos el método
        ReservationResponse response = service.createReservation(request);

        // Assert: comprobamos el resultado
        assertNotNull(response.getId());
        assertEquals("Sala A", response.getRoomName());
        assertEquals("Laura", response.getReservedBy());
    }

    @Test
    void shouldRejectInvalidDateRange() {

        ReservationService service = new ReservationService();

        ReservationRequest request = new ReservationRequest();
        request.setRoomName("Sala A");
        request.setReservedBy("Laura");
        request.setStartDateTime(LocalDateTime.of(2026, 12, 10, 12, 0));
        request.setEndDateTime(LocalDateTime.of(2026, 12, 10, 11, 0));

        assertThrows(
                InvalidReservationException.class,
                () -> service.createReservation(request));
    }

    @Test
    void shouldRejectOverlappingReservation() {

        ReservationService service = new ReservationService();

        ReservationRequest first = new ReservationRequest();
        first.setRoomName("Sala A");
        first.setReservedBy("Laura");
        first.setStartDateTime(LocalDateTime.of(2026, 12, 10, 10, 0));
        first.setEndDateTime(LocalDateTime.of(2026, 12, 10, 11, 0));

        service.createReservation(first);

        ReservationRequest second = new ReservationRequest();
        second.setRoomName("Sala A");
        second.setReservedBy("Carlos");
        second.setStartDateTime(LocalDateTime.of(2026, 12, 10, 10, 30));
        second.setEndDateTime(LocalDateTime.of(2026, 12, 10, 11, 30));

        assertThrows(
                ReservationConflictException.class,
                () -> service.createReservation(second));
    }
}