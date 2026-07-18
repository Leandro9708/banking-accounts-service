package com.tcs.challenge.account.repository;

import com.tcs.challenge.account.model.Movement;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface MovementRepository extends JpaRepository<Movement, Long> {

    List<Movement> findByAccountIdOrderByDateDesc(Long accountId);

    List<Movement> findByDateBetweenOrderByDateAsc(LocalDate startDate, LocalDate endDate);

    List<Movement> findByAccountIdAndDateBetweenOrderByDateAsc(Long accountId, LocalDate startDate, LocalDate endDate);

}
