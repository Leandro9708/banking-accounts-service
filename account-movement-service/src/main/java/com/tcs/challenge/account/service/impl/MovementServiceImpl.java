package com.tcs.challenge.account.service.impl;

import com.tcs.challenge.account.dto.request.MovementRequestDTO;
import com.tcs.challenge.account.dto.response.MovementResponseDTO;
import com.tcs.challenge.account.dto.response.ReportResponseDTO;
import com.tcs.challenge.account.exception.DuplicateResourceException;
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
            throw new IllegalArgumentException("El valor del movimiento no debe ser cero");
        }

        Account account = accountRepository.findByAccountNumber(request.getAccountNumber())
                .orElseThrow(() -> new ResourceNotFoundException("Cuenta", "número de cuenta", request.getAccountNumber()));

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
    public MovementResponseDTO findById(Long id) {
        Movement movement = movementRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Movimiento", "ID", id.toString()));
        return MovementMapper.toResponseDTO(movement);
    }

    @Override
    @Transactional
    public MovementResponseDTO update(Long id, MovementRequestDTO request) {
        if (request.getValue().compareTo(BigDecimal.ZERO) == 0) {
            throw new IllegalArgumentException("El valor del movimiento no debe ser cero");
        }

        Movement existing = movementRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Movimiento", "ID", id.toString()));

        Account account = accountRepository.findByAccountNumber(request.getAccountNumber())
                .orElseThrow(() -> new ResourceNotFoundException("Cuenta", "número de cuenta", request.getAccountNumber()));

        BigDecimal oldValue = existing.getValue();
        BigDecimal newValue = request.getValue();
        BigDecimal balanceAdjustment = newValue.subtract(oldValue);

        BigDecimal newBalance = account.getCurrentBalance().add(balanceAdjustment);
        if (newBalance.compareTo(BigDecimal.ZERO) < 0) {
            throw new InsufficientBalanceException(account.getAccountNumber());
        }

        MovementType type = newValue.compareTo(BigDecimal.ZERO) > 0
                ? MovementType.DEPOSIT
                : MovementType.WITHDRAWAL;

        existing.setMovementType(type);
        existing.setValue(newValue);
        existing.setBalance(newBalance);
        existing.setAccount(account);

        account.setCurrentBalance(newBalance);
        accountRepository.save(account);

        existing = movementRepository.save(existing);
        return MovementMapper.toResponseDTO(existing);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        Movement movement = movementRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Movimiento", "ID", id.toString()));

        Account account = movement.getAccount();
        BigDecimal reversedBalance = account.getCurrentBalance().subtract(movement.getValue());
        account.setCurrentBalance(reversedBalance);
        accountRepository.save(account);

        movementRepository.delete(movement);
    }

    @Override
    @Transactional(readOnly = true)
    public List<MovementResponseDTO> findByAccountNumber(String accountNumber) {
        Account account = accountRepository.findByAccountNumber(accountNumber)
                .orElseThrow(() -> new ResourceNotFoundException("Cuenta", "número de cuenta", accountNumber));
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
            throw new ResourceNotFoundException("Cuenta", "ID de cliente", clientId);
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
