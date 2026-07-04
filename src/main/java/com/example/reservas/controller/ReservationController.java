package com.example.reservas.controller;

import com.example.reservas.model.ReservationEvent;
import com.example.reservas.util.ReservationFilters;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

import java.time.Duration;
import java.util.List;

@RestController
@RequestMapping("/api/reservations")
public class ReservationController {

    private static final ReservationEvent DEFAULT_RESERVATION = new ReservationEvent(
            "DEFAULT-000",
            "Reserva Generica",
            1.00,
            List.of("default@airline.com")
    );

    @GetMapping(value = "/stream", produces = MediaType.APPLICATION_NDJSON_VALUE)
    public Flux<ReservationEvent> streamReservations() {
        return Flux.just(
                        new ReservationEvent("RES-001", "Ana Perez", 180.50, List.of("ana.perez@email.com")),
                        new ReservationEvent("RES-002", "Luis Gomez", -20.00, List.of("luis.gomez@email.com")),
                        new ReservationEvent("RES-003", "Maria Lopez", 250.00, List.of("maria.lopez@email.com", "maria.l@email.com")),
                        new ReservationEvent("RES-004", "Carlos Ruiz", 95.00, List.of()),
                        new ReservationEvent("RES-005", "Sofia Torres", 310.75, List.of("sofia.torres@email.com"))
                )
                .filter(ReservationFilters.VALID_RESERVATION)
                .doOnNext(ReservationFilters.PRINT_PROCESSED_EVENT)
                .defaultIfEmpty(DEFAULT_RESERVATION)
                .delayElements(Duration.ofSeconds(1));
    }
}
