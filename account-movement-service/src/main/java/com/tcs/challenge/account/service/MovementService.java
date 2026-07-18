package com.tcs.challenge.account.service;

import com.tcs.challenge.account.dto.request.MovementRequestDTO;
import com.tcs.challenge.account.dto.response.MovementResponseDTO;
import com.tcs.challenge.account.dto.response.ReportResponseDTO;

import java.time.LocalDate;
import java.util.List;

public interface MovementService {

    MovementResponseDTO create(MovementRequestDTO request);

    MovementResponseDTO findById(Long id);

    MovementResponseDTO update(Long id, MovementRequestDTO request);

    void delete(Long id);

    List<MovementResponseDTO> findByAccountNumber(String accountNumber);

    List<MovementResponseDTO> findAll();

    List<MovementResponseDTO> findByDateRange(LocalDate startDate, LocalDate endDate);

    ReportResponseDTO generateReport(String clientId, LocalDate startDate, LocalDate endDate);

}
