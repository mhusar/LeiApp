package leiapp.entity.dating.util;

import leiapp.entity.dating.DatingModifier;
import leiapp.entity.dating.SingleDating;

import static leiapp.entity.dating.DatingModifier.Modifier.*;

/**
 * A builder which computes the start year of a date.
 */
public class StartYearComputer {
    /**
     * Computes the start year of a date.
     *
     * @param modifier a modifier
     * @param number   a number for a year or a century
     * @return A year number.
     */
    public static Integer computeYear(DatingModifier.Modifier modifier, Integer number) {
        switch (modifier) {
            case CENTURY_AFTER:
                return (number * 100) + 1;
            case CENTURY_BEFORE:
                return ((number - 1) * 100) - 49;
            case CENTURY_CIRCA:
                return ((number - 1) * 100) - 24;
            case CENTURY_EXACT:
            case CENTURY_FIRST_DECADES:
            case CENTURY_START:
                return ((number - 1) * 100) + 1;
            case CENTURY_END:
                return (number * 100) - 4;
            case CENTURY_LAST_DECADES:
                return (number * 100) - 29;
            case CENTURY_MIDDLE:
                return (number * 100) -59;
            case YEAR_AFTER:
                return number + 1;
            case YEAR_BEFORE:
            case YEAR_CIRCA:
                return number - 5;
            case YEAR_EXACT:
            case YEAR_AND_FOLLOWING:
                return number;
        }

        throw new IllegalArgumentException();
    }

    /**
     * Computes the start year of a date.
     *
     * @param modifier      a modifier
     * @param ordinalNumber an ordinal number for countable parts of a century
     * @param number        a number for a century
     * @return A year number.
     */
    public static Integer computeYear(DatingModifier.Modifier modifier, Integer ordinalNumber, Integer number) {
        switch (modifier) {
            case CENTURY_DECADE:
                return ((number - 1) * 100) + ((ordinalNumber - 1) * 10) + 1;
            case CENTURY_DOUBLE_DECADE:
                return ((number - 1) * 100) + ((ordinalNumber - 1) * 20) + 1;
            case CENTURY_HALF:
                return ((number - 1) * 100) + ((ordinalNumber - 1) * 50) + 1;
            case CENTURY_QUARTER:
                return ((number - 1) * 100) + ((ordinalNumber - 1) * 25) + 1;
        }

        throw new IllegalArgumentException();
    }

    /**
     * Computes the start year of a single dating.
     *
     * @param singleDating a single dating
     * @return A year number.
     */
    public static Integer fromSingleDating(SingleDating singleDating) {
        DatingModifier.Modifier modifier = singleDating.getModifier();
        int year = 0;

        if (modifier == CENTURY_AFTER || modifier == CENTURY_BEFORE || modifier == CENTURY_CIRCA
                || modifier == CENTURY_EXACT || modifier == CENTURY_FIRST_DECADES || modifier == CENTURY_START
                || modifier == CENTURY_END || modifier == CENTURY_LAST_DECADES || modifier == CENTURY_MIDDLE
                || modifier == YEAR_AFTER || modifier == YEAR_AND_FOLLOWING || modifier == YEAR_BEFORE
                || modifier == YEAR_CIRCA || modifier == YEAR_EXACT) {
            year = computeYear(modifier, singleDating.getParam1());
        } else if (modifier == CENTURY_DECADE || modifier == CENTURY_DOUBLE_DECADE || modifier == CENTURY_HALF
                || modifier == CENTURY_QUARTER) {
            year = computeYear(modifier, singleDating.getParam1(), singleDating.getParam2());
        }

        return year;
    }
}
