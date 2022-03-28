package leiapp.entity.dating;

import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.time.temporal.TemporalAccessor;
import java.util.Date;

/**
 * A builder class for date ranges.
 */
public class DateRangeBuilder {
    /**
     * A data range with a start and an end date.
     */
    public static class DateRange {
        /**
         * Start date
         */
        public Date startDate;

        /**
         * End date.
         */
        public Date endDate;

        /**
         * Creates a DateRange.
         *
         * @param startDate start date
         * @param endDate end date
         */
        public DateRange(Date startDate, Date endDate) {
            this.startDate = startDate;
            this.endDate = endDate;
        }
    }

    /**
     * Creates a date range from two date strings.
     *
     * @param startDateString start date string
     * @param endDateString end date string
     * @return A range of dates.
     */
    private static DateRange toDateRange(String startDateString, String endDateString) {
        DateTimeFormatter formatter = DateTimeFormatter.ISO_LOCAL_DATE_TIME.withZone(ZoneId.of("UTC"));
        TemporalAccessor startAccessor = formatter.parse(startDateString);
        TemporalAccessor endAccessor = formatter.parse(endDateString);
        Instant startInstant = Instant.from(startAccessor);
        Instant endInstant = Instant.from(endAccessor);

        return new DateRange(Date.from(startInstant), Date.from(endInstant));
    }

    /**
     * Creates a date range for modifier CENTURY_CIRCA.
     *
     * @param century a century
     * @return A date range.
     */
    public static DateRange createCircaCenturyDateRange(Integer century) {
        String startDateString = String.format("%d-01-01T00:00:00", (century * 100) - 25);
        String endDateString = String.format("%d-12-31T23:59:59", (century * 100) + 25);

        return toDateRange(startDateString, endDateString);
    }

    /**
     * Creates a date range for modifier CENTURY_EXACT.
     *
     * @param century a century
     * @return A date range.
     */
    public static DateRange createExactCenturyDateRange(Integer century) {
        String startDateString = String.format("%d01-01-01T00:00:00", century - 1);
        String endDateString = String.format("%d00-12-31T23:59:59", century);

        return toDateRange(startDateString, endDateString);
    }

    /**
     * Creates a date range for modifier YEAR_CIRCA.
     *
     * @param year a year
     * @return A date range.
     */
    private static DateRange createCircaYearDateRange(Integer year) {
        String startDateString = String.format("%d-01-01T00:00:00", year);
        String endDateString = String.format("%d-12-31T23:59:59", year);

        return toDateRange(startDateString, endDateString);
    }

    /**
     * Creates a date range for modifier YEAR_EXACT.
     *
     * @param year a year
     * @return A date range.
     */
    public static DateRange createExactYearDateRange(Integer year) {
        String startDateString = String.format("%d-01-01T00:00:00", year - 5);
        String endDateString = String.format("%d-12-31T23:59:59", year + 5);

        return toDateRange(startDateString, endDateString);
    }

    /**
     * Creates a date range from one dating.
     *
     * @param startModifier a modifier
     * @param startNumber a number for a year or century
     * @return A range of dates.
     */
    public static DateRange createDateRange(DatingModifier.Modifier startModifier, Integer startNumber) {
        switch(startModifier) {
            case CENTURY_CIRCA:
                return createCircaCenturyDateRange(startNumber);
            case CENTURY_EXACT:
                return createExactCenturyDateRange(startNumber);
            case YEAR_CIRCA:
                return createCircaYearDateRange(startNumber);
            case YEAR_EXACT:
                return createExactYearDateRange(startNumber);
            default:
                throw new IllegalArgumentException();
        }
    }

    /**
     * Creates a date range from two datings.
     *
     * @param startModifier a modifier
     * @param startNumber a number for a year or century
     * @param endModifier a modifier
     * @param endNumber a number for a year or century
     * @return A range of dates.
     */
    public static DateRange createDateRange(DatingModifier.Modifier startModifier, Integer startNumber,
                                            DatingModifier.Modifier endModifier, Integer endNumber) {
        DateRange startDateRange = createDateRange(startModifier, startNumber);
        DateRange endDateRange = createDateRange(endModifier, endNumber);

        return new DateRange(startDateRange.startDate, endDateRange.endDate);
    }
}
