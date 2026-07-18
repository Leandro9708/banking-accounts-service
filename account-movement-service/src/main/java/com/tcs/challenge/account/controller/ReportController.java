package com.tcs.challenge.account.controller;

import com.tcs.challenge.account.dto.response.ReportResponseDTO;
import com.tcs.challenge.account.service.MovementService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

@RestController
@RequestMapping("/api/reportes")
@RequiredArgsConstructor
public class ReportController {

    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private static final String DATE_RANGE_SEPARATOR = ",";

    private final MovementService movementService;

    @GetMapping
    public ResponseEntity<ReportResponseDTO> generateReport(
            @RequestParam String cliente,
            @RequestParam String fecha) {
        List<LocalDate> dates = parseDateRange(fecha);
        ReportResponseDTO response = movementService.generateReport(cliente, dates.get(0), dates.get(1));
        return ResponseEntity.ok(response);
    }

    private List<LocalDate> parseDateRange(String fecha) {
        String[] parts = fecha.split(DATE_RANGE_SEPARATOR);
        if (parts.length != 2) {
            throw new IllegalArgumentException(
                    "Formato de rango de fechas inválido. Se esperaba: dd/MM/yyyy,dd/MM/yyyy pero se recibió: " + fecha);
        }
        return List.of(
                LocalDate.parse(parts[0].trim(), DATE_FORMATTER),
                LocalDate.parse(parts[1].trim(), DATE_FORMATTER));
    }

}
