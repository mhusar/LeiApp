package leiapp.entity.dating.util;

import com.sun.istack.Nullable;
import leiapp.entity.dating.DatingModifier;

import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.time.temporal.TemporalAccessor;

import static leiapp.entity.dating.DatingModifier.Modifier.*;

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
        public Instant startDate;

        /**
         * End date.
         */
        public Instant endDate;

        /**
         * Creates a DateRange.
         *
         * @param startDate start date
         * @param endDate end date
         */
        public DateRange(Instant startDate, Instant endDate) {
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

        return new DateRange(startInstant, endInstant);
    }

    /**
     * Creates a date range.
     *
     * @param startYear start year
     * @param endYear end year
     * @return A date range.
     */
    private static DateRange createDateRange(Integer startYear, Integer endYear) {
        String startDateString = String.format("%04d-01-01T00:00:00", startYear);
        String endDateString = String.format("%04d-12-31T23:59:59", endYear);

        return toDateRange(startDateString, endDateString);
    }

    /**
     * Checks if the combination of modifier and number is invalid.
     *
     * @param modifier a modifier
     * @param number a number
     * @return True or false.
     */
    public static boolean isNumberInvalid(DatingModifier.Modifier modifier, Integer number) {
        if (modifier.name().startsWith("CENTURY")) {
            return number <= 0 || number >= 22;
        } else if (modifier.name().startsWith("YEAR")) {
            return number <= 0 || number >= 2100;
        }

        return true;
    }

    /**
     * Checks if the combination of modifier and ordinal number is invalid.
     *
     * @param modifier a modifier
     * @param ordinalNumber an ordinal number
     * @return True or false.
     */
    public static boolean isOrdinalNumberInvalid(DatingModifier.Modifier modifier, Integer ordinalNumber) {
        if (modifier == CENTURY_DECADE && ordinalNumber >= 1 && ordinalNumber <= 10) {
            return false;
        } else if (modifier == CENTURY_DOUBLE_DECADE && ordinalNumber >= 1 && ordinalNumber <= 5) {
            return false;
        } else if (modifier == CENTURY_HALF && ordinalNumber >= 1 && ordinalNumber <= 2) {
            return false;
        }

        return modifier != CENTURY_QUARTER || ordinalNumber < 1 || ordinalNumber > 4;
    }

    /**
     * Creates a date range from one dating.
     *
     * @param modifier a modifier
     * @param number a number for a year or century
     * @return A range of dates.
     */
    public static DateRange createDateRange(DatingModifier.Modifier modifier, Integer number)
            throws IllegalArgumentException {
        if (modifier == CENTURY_DECADE || modifier == CENTURY_DOUBLE_DECADE || modifier == CENTURY_HALF
                || modifier == CENTURY_QUARTER) {
            throw new IllegalArgumentException();
        }

        if (isNumberInvalid(modifier, number)) {
            throw new IllegalArgumentException();
        }

        switch(modifier) {
            case CENTURY_AFTER:
                return createDateRange((number * 100) + 1, (number * 100) + 50);
            case CENTURY_BEFORE:
                return createDateRange(((number - 1) * 100) - 49, (number - 1) * 100);
            case CENTURY_CIRCA:
                return createDateRange(((number - 1) * 100) - 24, (number * 100) + 25);
            case CENTURY_END:
                return createDateRange((number * 100) - 4, number * 100);
            case CENTURY_EXACT:
                return createDateRange(((number - 1) * 100) + 1, number * 100);
            case CENTURY_FIRST_DECADES:
                return createDateRange(((number - 1) * 100) + 1, ((number - 1) * 100) + 30);
            case CENTURY_LAST_DECADES:
                return createDateRange((number * 100) - 29, number * 100);
            case CENTURY_START:
                return createDateRange(((number - 1) * 100) + 1, ((number - 1) * 100) + 5);
            case YEAR_AFTER:
                return createDateRange(number + 1, number + 5);
            case YEAR_BEFORE:
                return createDateRange(number - 5, number - 1);
            case YEAR_CIRCA:
                return createDateRange(number - 5, number + 5);
            case YEAR_EXACT:
                return createDateRange(number, number);
        }

        throw new IllegalArgumentException();
    }

    /**
     * Creates a date range from one dating.
     *
     * @param modifier a modifier
     * @param ordinalNumber an ordinal number for countable parts of a century
     * @param number a number for a century
     * @return A range of dates.
     */
    public static DateRange createDateRange(DatingModifier.Modifier modifier, Integer ordinalNumber, Integer number)
            throws IllegalArgumentException {
        if (isOrdinalNumberInvalid(modifier, ordinalNumber) || isNumberInvalid(modifier, number)) {
            throw new IllegalArgumentException();
        }

        switch (modifier) {
            case CENTURY_DECADE:
                return createDateRange(((number - 1) * 100) + 1 + (ordinalNumber - 1) * 10,
                        ((number - 1) * 100) + ordinalNumber * 10);
            case CENTURY_DOUBLE_DECADE:
                return createDateRange(((number - 1) * 100) + 1 + (ordinalNumber - 1) * 20,
                        ((number - 1) * 100) + ordinalNumber * 20);
            case CENTURY_HALF:
                return createDateRange(((number - 1) * 100) + 1 + (ordinalNumber - 1) * 50,
                        ((number - 1) * 100) + ordinalNumber * 50);
            case CENTURY_QUARTER:
                return createDateRange(((number - 1) * 100) + 1 + (ordinalNumber - 1) * 25,
                        ((number - 1) * 100) + ordinalNumber * 25);
        }

        throw new IllegalArgumentException();
    }

    /**
     * Creates a date range from two datings.
     *
     * @param startModifier a modifier
     * @param startOrdinalNumber an ordinal number (nullable)
     * @param startNumber a number for a year or century
     * @param endModifier a modifier
     * @param endOrdinalNumber an ordinal number (nullable)
     * @param endNumber a number for a year or century
     * @return A range of dates.
     */
    public static DateRange createDateRange(DatingModifier.Modifier startModifier, @Nullable Integer startOrdinalNumber,
                                            Integer startNumber, DatingModifier.Modifier endModifier,
                                            @Nullable Integer endOrdinalNumber, Integer endNumber)
            throws IllegalArgumentException {
        DateRange startDateRange, endDateRange;

        if (startOrdinalNumber != null) {
            startDateRange = createDateRange(startModifier, startOrdinalNumber, startNumber);
        } else {
            startDateRange = createDateRange(startModifier, startNumber);
        }

        if (endOrdinalNumber != null) {
            endDateRange = createDateRange(endModifier, endOrdinalNumber, endNumber);
        } else {
            endDateRange = createDateRange(endModifier, endNumber);
        }

        if (startDateRange.endDate.compareTo(endDateRange.startDate) > -1) {
            throw new IllegalArgumentException();
        }

        return new DateRange(startDateRange.startDate, endDateRange.endDate);
    }
}
