package leiapp.entity.dating.util;

import leiapp.entity.dating.DatingModifier;

import static leiapp.entity.dating.DatingModifier.Modifier.*;
import static leiapp.entity.dating.DatingModifier.Modifier.CENTURY_QUARTER;

/**
 * A builder class for a base number (“data ordinatrice”) used for grouping/ordering.
 */
public class DatingBaseOrderBuilder {
    /**
     * Creates a number with whom datings can be grouped/ordered.
     *
     * @param modifier a modifier
     * @param number a number for a year or a century
     * @return A number.
     */
    public static Integer createNumber(DatingModifier.Modifier modifier, Integer number) {
        if (modifier == CENTURY_DECADE || modifier == CENTURY_DOUBLE_DECADE || modifier == CENTURY_HALF
                || modifier == CENTURY_QUARTER) {
            throw new IllegalArgumentException();
        }

        if (DatingValidator.isNumberInvalid(modifier, number)) {
            throw new IllegalArgumentException();
        }

        switch(modifier) {
            case CENTURY_AFTER:
                return (number * 100) + 1;
            case CENTURY_BEFORE:
                return ((number - 1) * 100);
            case CENTURY_CIRCA:
            case CENTURY_EXACT:
            case CENTURY_FIRST_DECADES:
            case CENTURY_START:
                return ((number - 1) * 100) + 1;
            case CENTURY_END:
                return (number * 100) - 4;
            case CENTURY_LAST_DECADES:
                return (number * 100) - 29;
            case YEAR_AFTER:
                return number + 1;
            case YEAR_BEFORE:
                return number - 1;
            case YEAR_CIRCA:
            case YEAR_EXACT:
                return number;
        }

        throw new IllegalArgumentException();
    }

    /**
     * Creates a number with whom datings can be grouped/ordered.
     *
     * @param modifier a modifier
     * @param ordinalNumber an ordinal number for countable parts of a century
     * @param number a number for a century
     * @return A number.
     */
    public static Integer createNumber(DatingModifier.Modifier modifier, Integer ordinalNumber, Integer number) {
        if (DatingValidator.isOrdinalNumberInvalid(modifier, ordinalNumber)
                || DatingValidator.isNumberInvalid(modifier, number)) {
            throw new IllegalArgumentException();
        }

        switch(modifier) {
            case CENTURY_DECADE:
                return ((number - 1) * 100) + 1 + (ordinalNumber - 1) * 10;
            case CENTURY_DOUBLE_DECADE:
                return ((number - 1) * 100) + 1 + (ordinalNumber - 1) * 20;
            case CENTURY_HALF:
                return ((number - 1) * 100) + 1 + (ordinalNumber - 1) * 50;
            case CENTURY_QUARTER:
                return ((number - 1) * 100) + 1 + (ordinalNumber - 1) * 25;
        }

        throw new IllegalArgumentException();
    }
}
