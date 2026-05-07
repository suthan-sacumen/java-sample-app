package com.example.demo.dto.analytics;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/**
 * Data Transfer Object representing an analytics report response.
 * Used by the reporting microservice to return aggregated metrics,
 * trend data, and summary statistics to API consumers.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({
    "reportId",
    "reportName",
    "generatedAt",
    "timeRangeStart",
    "timeRangeEnd",
    "totalRecords",
    "summary",
    "metrics",
    "dataSeries"
})
public class ReportResponse {

    @JsonProperty("reportId")
    private UUID reportId;

    @JsonProperty("reportName")
    private String reportName;

    @JsonProperty("generatedAt")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSS")
    private LocalDateTime generatedAt;

    @JsonProperty("timeRangeStart")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSS")
    private LocalDateTime timeRangeStart;

    @JsonProperty("timeRangeEnd")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSS")
    private LocalDateTime timeRangeEnd;

    @JsonProperty("totalRecords")
    private Long totalRecords;

    @JsonProperty("summary")
    private ReportSummary summary;

    @JsonProperty("metrics")
    private Map<String, BigDecimal> metrics;

    @JsonProperty("dataSeries")
    private List<DataSeries> dataSeries;

    public ReportResponse() {
        this.reportId = UUID.randomUUID();
        this.generatedAt = LocalDateTime.now();
    }

    public ReportResponse(UUID reportId, String reportName, LocalDateTime generatedAt,
                          LocalDateTime timeRangeStart, LocalDateTime timeRangeEnd,
                          Long totalRecords, ReportSummary summary,
                          Map<String, BigDecimal> metrics, List<DataSeries> dataSeries) {
        this.reportId = reportId;
        this.reportName = reportName;
        this.generatedAt = generatedAt;
        this.timeRangeStart = timeRangeStart;
        this.timeRangeEnd = timeRangeEnd;
        this.totalRecords = totalRecords;
        this.summary = summary;
        this.metrics = metrics;
        this.dataSeries = dataSeries;
    }

    public UUID getReportId() {
        return reportId;
    }

    public void setReportId(UUID reportId) {
        this.reportId = reportId;
    }

    public String getReportName() {
        return reportName;
    }

    public void setReportName(String reportName) {
        this.reportName = reportName;
    }

    public LocalDateTime getGeneratedAt() {
        return generatedAt;
    }

    public void setGeneratedAt(LocalDateTime generatedAt) {
        this.generatedAt = generatedAt;
    }

    public LocalDateTime getTimeRangeStart() {
        return timeRangeStart;
    }

    public void setTimeRangeStart(LocalDateTime timeRangeStart) {
        this.timeRangeStart = timeRangeStart;
    }

    public LocalDateTime getTimeRangeEnd() {
        return timeRangeEnd;
    }

    public void setTimeRangeEnd(LocalDateTime timeRangeEnd) {
        this.timeRangeEnd = timeRangeEnd;
    }

    public Long getTotalRecords() {
        return totalRecords;
    }

    public void setTotalRecords(Long totalRecords) {
        this.totalRecords = totalRecords;
    }

    public ReportSummary getSummary() {
        return summary;
    }

    public void setSummary(ReportSummary summary) {
        this.summary = summary;
    }

    public Map<String, BigDecimal> getMetrics() {
        return metrics;
    }

    public void setMetrics(Map<String, BigDecimal> metrics) {
        this.metrics = metrics;
    }

    public List<DataSeries> getDataSeries() {
        return dataSeries;
    }

    public void setDataSeries(List<DataSeries> dataSeries) {
        this.dataSeries = dataSeries;
    }

    @Override
    public String toString() {
        return "ReportResponse{" +
                "reportId=" + reportId +
                ", reportName='" + reportName + '\'' +
                ", generatedAt=" + generatedAt +
                ", timeRangeStart=" + timeRangeStart +
                ", timeRangeEnd=" + timeRangeEnd +
                ", totalRecords=" + totalRecords +
                ", summary=" + summary +
                ", metrics=" + metrics +
                ", dataSeries=" + dataSeries +
                '}';
    }

    /**
     * Inner class representing a single data series within a report.
     * Each series contains a label and a list of numeric data points
     * that can be plotted on a chart or used for further analysis.
     */
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static class DataSeries {

        @JsonProperty("label")
        private String label;

        @JsonProperty("values")
        private List<BigDecimal> values;

        @JsonProperty("unit")
        private String unit;

        public DataSeries() {
        }

        public DataSeries(String label, List<BigDecimal> values, String unit) {
            this.label = label;
            this.values = values;
            this.unit = unit;
        }

        public String getLabel() {
            return label;
        }

        public void setLabel(String label) {
            this.label = label;
        }

        public List<BigDecimal> getValues() {
            return values;
        }

        public void setValues(List<BigDecimal> values) {
            this.values = values;
        }

        public String getUnit() {
            return unit;
        }

        public void setUnit(String unit) {
            this.unit = unit;
        }

        @Override
        public String toString() {
            return "DataSeries{" +
                    "label='" + label + '\'' +
                    ", values=" + values +
                    ", unit='" + unit + '\'' +
                    '}';
        }
    }

    /**
     * Inner class representing the summary section of a report.
     * Contains aggregate statistics such as mean, median, min, max,
     * and standard deviation computed across the dataset.
     */
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static class ReportSummary {

        @JsonProperty("mean")
        private BigDecimal mean;

        @JsonProperty("median")
        private BigDecimal median;

        @JsonProperty("minimum")
        private BigDecimal minimum;

        @JsonProperty("maximum")
        private BigDecimal maximum;

        @JsonProperty("standardDeviation")
        private BigDecimal standardDeviation;

        @JsonProperty("sampleSize")
        private Long sampleSize;

        public ReportSummary() {
        }

        public ReportSummary(BigDecimal mean, BigDecimal median, BigDecimal minimum,
                             BigDecimal maximum, BigDecimal standardDeviation, Long sampleSize) {
            this.mean = mean;
            this.median = median;
            this.minimum = minimum;
            this.maximum = maximum;
            this.standardDeviation = standardDeviation;
            this.sampleSize = sampleSize;
        }

        public BigDecimal getMean() {
            return mean;
        }

        public void setMean(BigDecimal mean) {
            this.mean = mean;
        }

        public BigDecimal getMedian() {
            return median;
        }

        public void setMedian(BigDecimal median) {
            this.median = median;
        }

        public BigDecimal getMinimum() {
            return minimum;
        }

        public void setMinimum(BigDecimal minimum) {
            this.minimum = minimum;
        }

        public BigDecimal getMaximum() {
            return maximum;
        }

        public void setMaximum(BigDecimal maximum) {
            this.maximum = maximum;
        }

        public BigDecimal getStandardDeviation() {
            return standardDeviation;
        }

        public void setStandardDeviation(BigDecimal standardDeviation) {
            this.standardDeviation = standardDeviation;
        }

        public Long getSampleSize() {
            return sampleSize;
        }

        public void setSampleSize(Long sampleSize) {
            this.sampleSize = sampleSize;
        }

        @Override
        public String toString() {
            return "ReportSummary{" +
                    "mean=" + mean +
                    ", median=" + median +
                    ", minimum=" + minimum +
                    ", maximum=" + maximum +
                    ", standardDeviation=" + standardDeviation +
                    ", sampleSize=" + sampleSize +
                    '}';
        }
    }
}