package leiapp.entity.dating;

import com.sun.istack.Nullable;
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
        modifierStringMap.put(CENTURY_DECADE, "%s decennio sec. %s");
        modifierStringMap.put(CENTURY_DOUBLE_DECADE, "%s ventennio sec. %s");
        modifierStringMap.put(CENTURY_END, "fine sec. %s");
        modifierStringMap.put(CENTURY_FIRST_DECADES, "primi decenni sec. %s");
        modifierStringMap.put(CENTURY_EXACT, "sec. %s");
        modifierStringMap.put(CENTURY_HALF, "%s metà sec. %s");
        modifierStringMap.put(CENTURY_LAST_DECADES, "ultimi decenni sec. %s");
        modifierStringMap.put(CENTURY_QUARTER, "%s quarto sec. %s");
        modifierStringMap.put(CENTURY_START, "inizio sec. %s");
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
     * Creates a date string for a decade of a century.
     *
     * @param ordinalNumber an ordinal number for a decade
     * @param century a number for a century
     * @return A date string.
     */
    public static String createDecadeString(Integer ordinalNumber, Integer century) {
        String[] ordinalStings = {"primo", "secondo", "terzo", "quarto", "quinto", "sesto", "settimo", "ottavo",
                "penultimo", "ultimo"};
        String ordinalString = ordinalStings[ordinalNumber - 1];

        return String.format(modifierStringMap.get(CENTURY_DECADE), ordinalString, RomanNumber.toRoman(century));
    }

    /**
     * Creates a date string for a double-decade of a century.
     *
     * @param ordinalNumber an ordinal number for a double-decade
     * @param century a number for a century
     * @return A date string.
     */
    public static String createDoubleDecadeString(Integer ordinalNumber, Integer century) {
        String[] ordinalStings = {"primo", "secondo", "terzo", "penultimo", "ultimo"};
        String ordinalString = ordinalStings[ordinalNumber - 1];

        return String.format(modifierStringMap.get(CENTURY_DOUBLE_DECADE), ordinalString, RomanNumber.toRoman(century));
    }

    /**
     * Creates a date string for a half of a century.
     *
     * @param ordinalNumber an ordinal number for a half of a century
     * @param century a number for a century
     * @return A date string.
     */
    public static String createHalfCenturyString(Integer ordinalNumber, Integer century) {
        String[] ordinalStings = {"prima", "seconda"};

        String ordinalString = ordinalStings[ordinalNumber - 1];
        return String.format(modifierStringMap.get(CENTURY_HALF), ordinalString, RomanNumber.toRoman(century));
    }

    /**
     * Creates a date string for a quarter of a century.
     *
     * @param ordinalNumber an ordinal number for a quarter of a century
     * @param century a number for a century
     * @return A date string.
     */
    public static String createQuarterCenturyString(Integer ordinalNumber, Integer century) {
        String[] ordinalStings = {"primo", "secondo", "terzo", "ultimo"};

        String ordinalString = ordinalStings[ordinalNumber - 1];
        return String.format(modifierStringMap.get(CENTURY_QUARTER), ordinalString, RomanNumber.toRoman(century));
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

    /**
     * Creates a date string.
     *
     * @param modifier a modifier
     * @param ordinalNumber an ordinal number for countable parts of a century
     * @param century a number for a century
     * @return A date string.
     */
    public static String createString(DatingModifier.Modifier modifier, Integer ordinalNumber, Integer century) {
        switch (modifier) {
            case CENTURY_DECADE:
                return createDecadeString(ordinalNumber, century);
            case CENTURY_DOUBLE_DECADE:
                return createDoubleDecadeString(ordinalNumber, century);
            case CENTURY_HALF:
                return createHalfCenturyString(ordinalNumber, century);
            case CENTURY_QUARTER:
                return createQuarterCenturyString(ordinalNumber, century);
        }

        throw new IllegalArgumentException();
    }

    /**
     * Creates a date string.
     *
     * @param startModifier a modifier
     * @param startOrdinalNumber an ordinal number for countable parts of a century (nullable)
     * @param startNumber a number for a year or century
     * @param endModifier a modifier
     * @param endOrdinalNumber an ordinal number for countable parts of a century (nullable)
     * @param endNumber a number for a year or century
     * @return A date string.
     */
    public static String createString(DatingModifier.Modifier startModifier, @Nullable Integer startOrdinalNumber,
                                      Integer startNumber, @Nullable DatingModifier.Modifier endModifier,
                                      Integer endOrdinalNumber, Integer endNumber) {
        String startDateString, endDateString;

        if (startModifier == CENTURY_EXACT && endModifier == CENTURY_EXACT) {
            return String.format("secc. %s-%s", RomanNumber.toRoman(startNumber), RomanNumber.toRoman(endNumber));
        }

        if (startOrdinalNumber != null) {
            startDateString = createString(startModifier, startOrdinalNumber, startNumber);
        } else {
            startDateString = createString(startModifier, startNumber);
        }

        if (endOrdinalNumber != null) {
            endDateString = createString(endModifier, endOrdinalNumber, endNumber);
        } else {
            endDateString = createString(endModifier, endNumber);
        }

        if (startDateString.contains(" ") || endDateString.contains(" ")) {
            return String.format("%s - %s", startDateString, endDateString);
        } else {
            return String.format("%s-%s", startDateString, endDateString);
        }
    }
}
