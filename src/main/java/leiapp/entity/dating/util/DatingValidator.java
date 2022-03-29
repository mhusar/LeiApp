package leiapp.entity.dating.util;

import leiapp.entity.dating.DatingModifier;

import static leiapp.entity.dating.DatingModifier.Modifier.*;
import static leiapp.entity.dating.DatingModifier.Modifier.CENTURY_QUARTER;

/**
 * A helper class for number validation.
 */
public class DatingValidator {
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
}
