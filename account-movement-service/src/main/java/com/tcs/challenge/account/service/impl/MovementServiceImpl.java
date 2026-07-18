package com.tcs.challenge.account.service.impl;

import com.tcs.challenge.account.dto.request.MovementRequestDTO;
import com.tcs.challenge.account.dto.response.MovementResponseDTO;
import com.tcs.challenge.account.dto.response.ReportResponseDTO;
import com.tcs.challenge.account.exception.InsufficientBalanceException;
import com.tcs.challenge.account.exception.ResourceNotFoundException;
import com.tcs.challenge.account.mapper.MovementMapper;
import com.tcs.challenge.account.model.Account;
import com.tcs.challenge.account.model.Movement;
import com.tcs.challenge.account.model.MovementType;
import com.tcs.challenge.account.repository.AccountRepository;
import com.tcs.challenge.account.repository.MovementRepository;
import com.tcs.challenge.account.service.MovementService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class MovementServiceImpl implements MovementService {

    private final AccountRepository accountRepository;
    private final MovementRepository movementRepository;

    @Override
    @Transactional
    public MovementResponseDTO create(MovementRequestDTO request) {
        if (request.getValue().compareTo(BigDecimal.ZERO) == 0) {
            throw new IllegalArgumentException("Movement value must not be zero");
        }

        Account account = accountRepository.findByAccountNumber(request.getAccountNumber())
                .orElseThrow(() -> new ResourceNotFoundException("Account", "accountNumber", request.getAccountNumber()));

        MovementType type = request.getValue().compareTo(BigDecimal.ZERO) > 0
                ? MovementType.DEPOSIT
                : MovementType.WITHDRAWAL;

        BigDecimal newBalance = account.getCurrentBalance().add(request.getValue());

        if (newBalance.compareTo(BigDecimal.ZERO) < 0) {
            throw new InsufficientBalanceException(account.getAccountNumber());
        }

        Movement movement = new Movement();
        movement.setDate(LocalDate.now());
        movement.setMovementType(type);
        movement.setValue(request.getValue());
        movement.setBalance(newBalance);
        movement.setAccount(account);

        account.setCurrentBalance(newBalance);
        accountRepository.save(account);

        movement = movementRepository.save(movement);
        return MovementMapper.toResponseDTO(movement);
    }

    @Override
    @Transactional(readOnly = true)
    public List<MovementResponseDTO> findByAccountNumber(String accountNumber) {
        Account account = accountRepository.findByAccountNumber(accountNumber)
                .orElseThrow(() -> new ResourceNotFoundException("Account", "accountNumber", accountNumber));
        return movementRepository.findByAccountIdOrderByDateDesc(account.getId()).stream()
                .map(MovementMapper::toResponseDTO)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<MovementResponseDTO> findAll() {
        return movementRepository.findAll(Sort.by(Sort.Direction.DESC, "date")).stream()
                .map(MovementMapper::toResponseDTO)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<MovementResponseDTO> findByDateRange(LocalDate startDate, LocalDate endDate) {
        return movementRepository.findByDateBetweenOrderByDateAsc(startDate, endDate).stream()
                .map(MovementMapper::toResponseDTO)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public ReportResponseDTO generateReport(String clientId, LocalDate startDate, LocalDate endDate) {
        List<Account> accounts = accountRepository.findByClientId(clientId);

        if (accounts.isEmpty()) {
            throw new ResourceNotFoundException("Account", "clientId", clientId);
        }

        List<ReportResponseDTO.AccountReport> accountReports = new ArrayList<>();

        for (Account account : accounts) {
            List<Movement> movements = movementRepository
                    .findByAccountIdAndDateBetweenOrderByDateAsc(account.getId(), startDate, endDate);

            List<ReportResponseDTO.MovementReport> movementReports = movements.stream()
                    .map(m -> ReportResponseDTO.MovementReport.builder()
                            .date(m.getDate().toString())
                            .movementType(m.getMovementType().name())
                            .value(m.getValue())
                            .balance(m.getBalance())
                            .build())
                    .toList();

            accountReports.add(ReportResponseDTO.AccountReport.builder()
                    .accountNumber(account.getAccountNumber())
                    .accountType(account.getAccountType().name())
                    .initialBalance(account.getInitialBalance())
                    .currentBalance(account.getCurrentBalance())
                    .status(account.getStatus())
                    .movements(movementReports)
                    .build());
        }

        return ReportResponseDTO.builder()
                .clientId(clientId)
                .accounts(accountReports)
                .build();
    }

}
