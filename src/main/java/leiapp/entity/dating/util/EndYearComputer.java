package leiapp.entity.dating.util;

import leiapp.entity.dating.DatingModifier;
import leiapp.entity.dating.SingleDating;

import static leiapp.entity.dating.DatingModifier.Modifier.*;

/**
 * A builder which computes the end year of a date.
 */
public class EndYearComputer {
    /**
     * Computes the end year of a date.
     *
     * @param modifier a modifier
     * @param number   a number for a year or a century
     * @return A year number.
     */
    public static Integer computeYear(DatingModifier.Modifier modifier, Integer number) {
        Integer startYear = StartYearComputer.computeYear(modifier, number);

        return startYear + DatingModifier.getModifierYears(modifier) - 1;
    }

    /**
     * Computes the end year of a date.
     *
     * @param modifier      a modifier
     * @param ordinalNumber an ordinal number for countable parts of a century
     * @param number        a number for a century
     * @return A year number.
     */
    public static Integer computeYear(DatingModifier.Modifier modifier, Integer ordinalNumber, Integer number) {
        Integer startYear = StartYearComputer.computeYear(modifier, ordinalNumber, number);

        return startYear + DatingModifier.getModifierYears(modifier) - 1;
    }

    /**
     * Computes the end year of a single dating.
     *
     * @param singleDating a single dating
     * @return A year number.
     */
    public static Integer fromSingleDating(SingleDating singleDating) {
        DatingModifier.Modifier modifier = singleDating.getModifier();
        int year = 0;

        if (modifier == ACCORDING_TO_SOURCE || modifier == CENTURY_NOT_BEFORE || modifier == NO_DATING
                || modifier == NOT_CLEAR || modifier == YEAR_AND_FOLLOWING || modifier == YEAR_SINCE) {
            return 9999;
        } else if (modifier == CENTURY_DOUBLE) { // CENTURY_EXACT is used to compute the end year
            return computeYear(CENTURY_EXACT, singleDating.getParam2());
        }  else if (modifier == CENTURY_EXACT || modifier == CENTURY_FIRST_DECADES || modifier == CENTURY_START
                || modifier == CENTURY_END || modifier == CENTURY_LAST_DECADES || modifier == CENTURY_MIDDLE
                || modifier == YEAR_CIRCA || modifier == YEAR_EXACT) {
            year = computeYear(modifier, singleDating.getParam1());
        } else if (modifier == CENTURY_DECADE || modifier == CENTURY_DOUBLE_DECADE || modifier == CENTURY_HALF
                || modifier == CENTURY_QUARTER) {
            year = computeYear(modifier, singleDating.getParam1(), singleDating.getParam2());
        }

        return year;
    }
}
