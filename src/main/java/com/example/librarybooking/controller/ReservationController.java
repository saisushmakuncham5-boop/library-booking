package com.example.librarybooking.controller;

import com.example.librarybooking.entity.Reservation;
import com.example.librarybooking.service.ReservationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
        import java.util.List;

@RestController
@RequiredArgsConstructor
public class ReservationController {

    private final ReservationService reservationService;

    @PostMapping("/api/reservations")
    public ResponseEntity<Reservation> reserveBook(
            @RequestParam Long userId,
            @RequestParam Long bookId) {
        return ResponseEntity.ok(
                reservationService.reserveBook(userId, bookId));
    }

    @GetMapping("/api/users/{id}/reservations")
    public ResponseEntity<List<Reservation>> getUserReservations(
            @PathVariable Long id) {
        return ResponseEntity.ok(
                reservationService.getUserReservations(id));
    }

    @GetMapping("/api/admin/reservations")
    public ResponseEntity<List<Reservation>> getAllReservations() {
        return ResponseEntity.ok(
                reservationService.getAllReservations());
    }
}