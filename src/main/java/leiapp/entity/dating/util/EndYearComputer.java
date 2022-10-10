package leiapp.entity.dating.util;

import leiapp.entity.dating.Dating;
import leiapp.entity.dating.DatingModifier;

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

        return startYear + DatingModifier.getModifierYears(modifier);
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

        return startYear + DatingModifier.getModifierYears(modifier);
    }

    /**
     * Computes the end year of a dating start a Dating object.
     *
     * @param dating a dating
     * @return A year number.
     */
    public static Integer fromDating(Dating dating) {
        DatingModifier.Modifier startModifier = dating.getStartModifier();
        DatingModifier.Modifier endModifier = dating.getEndModifier();

        if (endModifier == null) {
            if (startModifier == CENTURY_AFTER || startModifier == CENTURY_BEFORE || startModifier == CENTURY_CIRCA
                    || startModifier == CENTURY_EXACT || startModifier == CENTURY_FIRST_DECADES
                    || startModifier == CENTURY_START || startModifier == CENTURY_END || startModifier == CENTURY_LAST_DECADES
                    || startModifier == YEAR_AFTER || startModifier == YEAR_BEFORE || startModifier == YEAR_CIRCA
                    || startModifier == YEAR_EXACT) {
                return computeYear(startModifier, dating.getStartParameter1());
            } else if (startModifier == CENTURY_DECADE || startModifier == CENTURY_DOUBLE_DECADE
                    || startModifier == CENTURY_HALF || startModifier == CENTURY_QUARTER) {
                return computeYear(startModifier, dating.getStartParameter1(), dating.getStartParameter2());
            }
        } else {
            if (endModifier == CENTURY_AFTER || endModifier == CENTURY_BEFORE || endModifier == CENTURY_CIRCA
                    || endModifier == CENTURY_EXACT || endModifier == CENTURY_FIRST_DECADES
                    || endModifier == CENTURY_START || endModifier == CENTURY_END || endModifier == CENTURY_LAST_DECADES
                    || endModifier == YEAR_AFTER || endModifier == YEAR_BEFORE || endModifier == YEAR_CIRCA
                    || endModifier == YEAR_EXACT) {
                return computeYear(endModifier, dating.getStartParameter1());
            } else if (endModifier == CENTURY_DECADE || endModifier == CENTURY_DOUBLE_DECADE
                    || endModifier == CENTURY_HALF || endModifier == CENTURY_QUARTER) {
                return computeYear(endModifier, dating.getStartParameter1(), dating.getStartParameter2());
            }
        }

        throw new IllegalArgumentException();
    }
}
