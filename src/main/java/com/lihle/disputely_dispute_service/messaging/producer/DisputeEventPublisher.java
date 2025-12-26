package com.lihle.disputely_dispute_service.messaging.producer;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.lihle.disputely_dispute_service.messaging.event.DisputeCreatedEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.connection.stream.RecordId;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

@Slf4j
@Component
@RequiredArgsConstructor
public class DisputeEventPublisher {

    private static final String STREAM_KEY = "dispute-created";

    private final RedisTemplate<String, Object> redisTemplate;
    private final ObjectMapper objectMapper;

    /**
     * Publish a DisputeCreatedEvent to Redis Stream
     */
    public void publishDisputeCreated(DisputeCreatedEvent event) {
        log.info("Publishing dispute created event, dispute id: {}", event.getDisputeId());

        try {
            String json = objectMapper.writeValueAsString(event);

            Map<String, String> map = new HashMap<>();
            map.put("event", json);

            RecordId recordId = redisTemplate.opsForStream().add(STREAM_KEY, map);

            log.info("Successfully published to stream: {}, recordId: {}", STREAM_KEY, recordId);

        } catch (Exception e) {
            log.error("Failed to publish dispute created event", e);
            throw new RuntimeException("Failed to publish event to Redis Stream", e);
        }
    }
}
