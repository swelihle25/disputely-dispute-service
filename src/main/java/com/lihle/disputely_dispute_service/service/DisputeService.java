package com.lihle.disputely_dispute_service.service;

import com.lihle.disputely_dispute_service.dao.entity.Dispute;
import com.lihle.disputely_dispute_service.dao.repository.DisputeRepository;
import com.lihle.disputely_dispute_service.dto.DisputeRequest;
import com.lihle.disputely_dispute_service.dto.DisputeResponse;
import com.lihle.disputely_dispute_service.messaging.event.DisputeCreatedEvent;
import com.lihle.disputely_dispute_service.messaging.producer.DisputeEventPublisher;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class DisputeService {

    private final DisputeRepository repository;
    private final DisputeEventPublisher eventPublisher;

    public DisputeResponse createDispute(DisputeRequest request) {
        Dispute dispute = new Dispute(
                request.getTransactionReference(),
                request.getAccountNumber(),
                request.getReason(),
                "PENDING"
        );
        repository.save(dispute);

        DisputeCreatedEvent event = new DisputeCreatedEvent(
                dispute.getId(),
                dispute.getTransactionReference(),
                dispute.getAccountNumber(),
                dispute.getReason(),
                dispute.getStatus()
        );
        eventPublisher.publishDisputeCreated(event);

        log.info("Successfully published dispute created event");

        return new DisputeResponse(
                dispute.getTransactionReference(),
                dispute.getAccountNumber(),
                dispute.getStatus(),
                dispute.getReason()
        );
    }

    public List<DisputeResponse> getDisputesForAccount(String customerId, String accountNumber) {
        return repository.findByAccountNumber(accountNumber)
                .stream()
                .map(d -> new DisputeResponse(
                        d.getTransactionReference(),
                        d.getAccountNumber(),
                        d.getStatus(),
                        d.getReason()))
                .collect(Collectors.toList());
    }
}
