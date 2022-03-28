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
     * Creates a date range.
     *
     * @param startYear start year
     * @param endYear end year
     * @return A date range.
     */
    public static DateRange createDateRange(Integer startYear, Integer endYear) {
        String startDateString = String.format("%d-01-01T00:00:00", startYear);
        String endDateString = String.format("%d-12-31T23:59:59", endYear);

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
            case CENTURY_AFTER:
                return createDateRange((startNumber * 100) + 1, (startNumber * 100) + 50);
            case CENTURY_BEFORE:
                return createDateRange(((startNumber - 1) * 100) - 49, (startNumber - 1) * 100);
            case CENTURY_CIRCA:
                return createDateRange(((startNumber - 1) * 100) - 24, (startNumber * 100) + 25);
            case CENTURY_EXACT:
                return createDateRange(((startNumber - 1) * 100) + 1, startNumber * 100);
            case YEAR_AFTER:
                return createDateRange(startNumber + 5, startNumber + 1);
            case YEAR_BEFORE:
                return createDateRange(startNumber - 5, startNumber - 1);
            case YEAR_CIRCA:
                return createDateRange(startNumber - 5, startNumber + 5);
            case YEAR_EXACT:
                return createDateRange(startNumber, startNumber);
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
