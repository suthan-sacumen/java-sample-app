package com.example.demo.service.analytics;

import com.example.demo.model.analytics.AnalyticsEvent;
import com.example.demo.model.analytics.AnalyticsReport;
import com.example.demo.model.analytics.AnalyticsFilter;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

/**
 * Service responsible for collecting, processing and querying analytics data.
 * Provides operations for event tracking, aggregation, and report generation.
 */
public interface AnalyticsService {

    /**
     * Records a new analytics event in the system.
     *
     * @param event the event to track; must not be null
     * @return the persisted event with assigned identifier
     */
    AnalyticsEvent trackEvent(AnalyticsEvent event);

    /**
     * Retrieves an event by its unique identifier.
     *
     * @param id event identifier
     * @return the event if found, otherwise {@link Optional#empty()}
     */
    Optional<AnalyticsEvent> findEventById(String id);

    /**
     * Returns all events matching the given filter criteria.
     *
     * @param filter criteria for filtering events; can be empty for all events
     * @return list of matching events
     */
    List<AnalyticsEvent> findEvents(AnalyticsFilter filter);

    /**
     * Returns a paginated view of events matching the given filter.
     *
     * @param filter   filtering criteria
     * @param pageable pagination information
     * @return a page of events
     */
    Page<AnalyticsEvent> findEvents(AnalyticsFilter filter, Pageable pageable);

    /**
     * Generates an analytics report based on the specified filter parameters.
     * The report includes aggregated metrics such as counts, averages, and trends.
     *
     * @param filter criteria defining the scope of the report
     * @return the generated analytics report
     */
    AnalyticsReport generateReport(AnalyticsFilter filter);

    /**
     * Exports analytics data for a given filter to a generic byte array.
     * The format is determined by the implementation (e.g., CSV, JSON, PDF).
     *
     * @param filter criteria for data selection
     * @param format the desired export format (e.g., "csv", "json")
     * @return byte array containing the exported data
     */
    byte[] exportData(AnalyticsFilter filter, String format);

    /**
     * Deletes events older than the specified number of days.
     *
     * @param olderThanDays events older than this many days will be removed
     * @return count of deleted events
     */
    long purgeOldEvents(int olderThanDays);
}