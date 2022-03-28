package leiapp.entity.dating;

import leiapp.util.RomanNumber;

import java.util.HashMap;
import java.util.Map;

import static leiapp.entity.dating.DatingModifier.Modifier.*;

/**
 * A builder class for date strings.
 */
public class DateStringBuilder {
    /**
     * Mapping of modifiers and date strings.
     */
    private static final Map<DatingModifier.Modifier, String> modifierStringMap = new HashMap<>();

    static {
        modifierStringMap.put(CENTURY_AFTER, "dopo sec. %s");
        modifierStringMap.put(CENTURY_BEFORE, "ante sec. %s");
        modifierStringMap.put(CENTURY_CIRCA, "sec. %s ca.");
        modifierStringMap.put(CENTURY_EXACT, "sec. %s");
        modifierStringMap.put(YEAR_AFTER, "dopo %d");
        modifierStringMap.put(YEAR_BEFORE, "ante %d");
        modifierStringMap.put(YEAR_CIRCA, "%d ca.");
        modifierStringMap.put(YEAR_EXACT, "%d");
    }

    /**
     * Creates a date string for century modifiers.
     *
     * @param modifier a modifier
     * @param century a number for a century
     * @return A date string.
     */
    private static String createCenturyString(DatingModifier.Modifier modifier, Integer century) {
        return String.format(modifierStringMap.get(modifier), RomanNumber.toRoman(century));
    }

    /**
     * Creates a date string for year modifiers.
     *
     * @param modifier a modifier
     * @param year a number for a year
     * @return A date string.
     */
    private static String createYearString(DatingModifier.Modifier modifier, Integer year) {
        return String.format(modifierStringMap.get(modifier), year);
    }

    /**
     * Creates a date string.
     *
     * @param modifier a modifier
     * @param number a number for a year or century
     * @return A date string.
     */
    public static String createString(DatingModifier.Modifier modifier, Integer number) {
        if (modifier.name().startsWith("CENTURY")) {
            return createCenturyString(modifier, number);
        } else if (modifier.name().startsWith("YEAR")) {
            return createYearString(modifier, number);
        }

        throw new IllegalArgumentException();
    }
}
