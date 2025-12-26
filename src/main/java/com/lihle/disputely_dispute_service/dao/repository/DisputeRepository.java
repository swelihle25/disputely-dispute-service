package com.lihle.disputely_dispute_service.dao.repository;

import com.lihle.disputely_dispute_service.dao.entity.Dispute;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DisputeRepository extends JpaRepository<Dispute, Long> {
    List<Dispute> findByAccountNumber(String accountNumber);
}
