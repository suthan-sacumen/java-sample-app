package com.example.demo.mapper.analytics;

import com.example.demo.model.EventLog;
import org.apache.ibatis.annotations.*;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

/**
 * MyBatis mapper interface for performing CRUD and analytical queries on event_log records.
 * Maps SQL statements defined via annotations directly to the underlying database.
 */
@Mapper
public interface EventLogMapper {

    /**
     * Retrieves a single event log entry by its primary key.
     *
     * @param id the unique identifier of the event log
     * @return an Optional containing the found event log, or empty if not found
     */
    @Select("SELECT id, event_type, payload, metadata, created_at, processed_at " +
            "FROM event_log WHERE id = #{id}")
    @Results(id = "eventLogResult", value = {
            @Result(property = "id", column = "id", id = true),
            @Result(property = "eventType", column = "event_type"),
            @Result(property = "payload", column = "payload"),
            @Result(property = "metadata", column = "metadata"),
            @Result(property = "createdAt", column = "created_at"),
            @Result(property = "processedAt", column = "processed_at")
    })
    Optional<EventLog> findById(Long id);

    /**
     * Returns all event log entries, potentially large result set.
     * Consider adding pagination for production use.
     *
     * @return list of all event logs
     */
    @Select("SELECT id, event_type, payload, metadata, created_at, processed_at FROM event_log")
    @ResultMap("eventLogResult")
    List<EventLog> findAll();

    /**
     * Inserts a new event log record and populates the generated primary key.
     *
     * @param eventLog the event log to persist
     * @return number of rows inserted (1 on success)
     */
    @Insert("INSERT INTO event_log (event_type, payload, metadata, created_at) " +
            "VALUES (#{eventType}, #{payload}, #{metadata}, #{createdAt})")
    @Options(useGeneratedKeys = true, keyProperty = "id", keyColumn = "id")
    int insert(EventLog eventLog);

    /**
     * Updates an existing event log record. Only the mutable fields are changed.
     *
     * @param eventLog the event log containing new values
     * @return number of rows affected
     */
    @Update("UPDATE event_log SET event_type = #{eventType}, payload = #{payload}, " +
            "metadata = #{metadata}, processed_at = #{processedAt} WHERE id = #{id}")
    int update(EventLog eventLog);

    /**
     * Deletes an event log by its unique identifier.
     *
     * @param id the primary key of the event log to remove
     * @return number of rows deleted
     */
    @Delete("DELETE FROM event_log WHERE id = #{id}")
    int deleteById(Long id);

    /**
     * Finds all event logs of a specific event type (case-sensitive).
     *
     * @param eventType the type of event to filter by
     * @return list of matching event logs
     */
    @Select("SELECT id, event_type, payload, metadata, created_at, processed_at " +
            "FROM event_log WHERE event_type = #{eventType}")
    @ResultMap("eventLogResult")
    List<EventLog> findByEventType(@Param("eventType") String eventType);

    /**
     * Returns a count of events grouped by event type for analytical dashboards.
     *
     * @return list of maps with keys: event_type, count
     */
    @Select("SELECT event_type, COUNT(*) AS count FROM event_log GROUP BY event_type ORDER BY count DESC")
    @Results({
            @Result(property = "eventType", column = "event_type"),
            @Result(property = "count", column = "count")
    })
    List<EventTypeCount> countByEventType();

    /**
     * Retrieves event logs within a given time window for analytics processing.
     *
     * @param start inclusive start timestamp
     * @param end   exclusive end timestamp
     * @return list of event logs filtered by creation time
     */
    @Select("SELECT id, event_type, payload, metadata, created_at, processed_at " +
            "FROM event_log WHERE created_at >= #{start} AND created_at < #{end}")
    @ResultMap("eventLogResult")
    List<EventLog> findByCreatedAtBetween(@Param("start") LocalDateTime start,
                                          @Param("end") LocalDateTime end);

    /**
     * Nested mapping class for aggregation results (event type count).
     */
    class EventTypeCount {
        private String eventType;
        private long count;

        public String getEventType() { return eventType; }
        public void setEventType(String eventType) { this.eventType = eventType; }
        public long getCount() { return count; }
        public void setCount(long count) { this.count = count; }
    }
}