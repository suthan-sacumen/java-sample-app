package com.example.demo.repository.analytics;

import com.example.demo.domain.analytics.Metric;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Repository for managing {@link Metric} entities.
 * Provides standard CRUD operations along with custom query methods.
 */
@Repository
public interface MetricRepository extends JpaRepository<Metric, Long> {

    /**
     * Finds all metrics with a given type.
     * @param type the metric type
     * @return list of metrics
     */
    List<Metric> findByType(String type);

    /**
     * Finds metrics recorded between the given timestamps.
     * @param start the start timestamp (inclusive)
     * @param end the end timestamp (inclusive)
     * @return list of metrics
     */
    List<Metric> findByTimestampBetween(LocalDateTime start, LocalDateTime end);

    /**
     * Finds metrics by type and timestamp after a given point.
     * @param type the metric type
     * @param timestamp the timestamp after which to search
     * @return list of metrics
     */
    @Query("SELECT m FROM Metric m WHERE m.type = :type AND m.timestamp >= :timestamp")
    List<Metric> findByTypeAndTimestampAfter(@Param("type") String type, @Param("timestamp") LocalDateTime timestamp);
}