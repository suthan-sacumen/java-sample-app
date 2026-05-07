package com.example.demo.service.analytics;

import com.example.demo.model.AnalyticsEvent;
import com.example.demo.repository.AnalyticsEventRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class AnalyticsServiceImpl implements AnalyticsService {

    private static final Logger logger = LoggerFactory.getLogger(AnalyticsServiceImpl.class);

    private final AnalyticsEventRepository eventRepository;

    @Autowired
    public AnalyticsServiceImpl(AnalyticsEventRepository eventRepository) {
        this.eventRepository = eventRepository;
    }

    @Override
    @Transactional
    public void trackEvent(String eventType, String userId, Map<String, Object> properties) {
        logger.debug("Tracking event: type={}, userId={}", eventType, userId);
        AnalyticsEvent event = new AnalyticsEvent();
        event.setEventType(eventType);
        event.setUserId(userId);
        event.setProperties(properties);
        event.setTimestamp(LocalDateTime.now());
        eventRepository.save(event);
    }

    @Override
    @Transactional(readOnly = true)
    public List<AnalyticsEvent> getEventsByUser(String userId, LocalDateTime start, LocalDateTime end) {
        logger.debug("Fetching events for user: {} between {} and {}", userId, start, end);
        return eventRepository.findByUserIdAndTimestampBetween(userId, start, end);
    }

    @Override
    @Transactional(readOnly = true)
    public Map<String, Long> getEventCountsByType(LocalDateTime start, LocalDateTime end) {
        logger.debug("Calculating event counts by type between {} and {}", start, end);
        List<AnalyticsEvent> events = eventRepository.findByTimestampBetween(start, end);
        return events.stream()
                .collect(Collectors.groupingBy(AnalyticsEvent::getEventType, Collectors.counting()));
    }

    @Override
    @Transactional(readOnly = true)
    public long getTotalEventCount() {
        return eventRepository.count();
    }
}