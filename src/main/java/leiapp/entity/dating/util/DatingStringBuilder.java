package leiapp.entity.dating.util;

import leiapp.entity.dating.Dating;
import leiapp.entity.dating.DatingModifier;
import leiapp.util.RomanNumber;

import java.util.HashMap;
import java.util.Map;

import static leiapp.entity.dating.DatingModifier.Modifier.*;

/**
 * A builder class for dating strings.
 */
public class DatingStringBuilder {
    /**
     * Mapping of modifiers and dating strings.
     */
    private static final Map<DatingModifier.Modifier, String> modifierStringMap = new HashMap<>();

    static {
        modifierStringMap.put(CENTURY_AFTER, "dopo sec. %s");
        modifierStringMap.put(CENTURY_BEFORE, "ante sec. %s");
        modifierStringMap.put(CENTURY_CIRCA, "sec. %s ca.");
        modifierStringMap.put(CENTURY_DECADE, "%s decennio sec. %s");
        modifierStringMap.put(CENTURY_DOUBLE_DECADE, "%s ventennio sec. %s");
        modifierStringMap.put(CENTURY_END, "fine sec. %s");
        modifierStringMap.put(CENTURY_EXACT, "sec. %s");
        modifierStringMap.put(CENTURY_FIRST_DECADES, "primi decenni sec. %s");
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
     * Creates a dating string for century modifiers.
     *
     * @param modifier a modifier
     * @param century  a number for a century
     * @return A dating string.
     */
    private static String createCenturyString(DatingModifier.Modifier modifier, Integer century) {
        return String.format(modifierStringMap.get(modifier), RomanNumber.toRoman(century));
    }

    /**
     * Creates a dating string for year modifiers.
     *
     * @param modifier a modifier
     * @param year     a number for a year
     * @return A dating string.
     */
    private static String createYearString(DatingModifier.Modifier modifier, Integer year) {
        return String.format(modifierStringMap.get(modifier), year);
    }

    /**
     * Creates a dating string for a decade of a century.
     *
     * @param ordinalNumber an ordinal number for a decade
     * @param century       a number for a century
     * @return A dating string.
     */
    private static String createDecadeString(Integer ordinalNumber, Integer century)
            throws IllegalArgumentException {
        String[] ordinalStings = {"primo", "secondo", "terzo", "quarto", "quinto", "sesto", "settimo", "ottavo",
                "penultimo", "ultimo"};
        String ordinalString = ordinalStings[ordinalNumber - 1];

        return String.format(modifierStringMap.get(CENTURY_DECADE), ordinalString, RomanNumber.toRoman(century));
    }

    /**
     * Creates a dating string for a double-decade of a century.
     *
     * @param ordinalNumber an ordinal number for a double-decade
     * @param century       a number for a century
     * @return A dating string.
     */
    private static String createDoubleDecadeString(Integer ordinalNumber, Integer century)
            throws IllegalArgumentException {
        String[] ordinalStings = {"primo", "secondo", "terzo", "penultimo", "ultimo"};
        String ordinalString = ordinalStings[ordinalNumber - 1];

        return String.format(modifierStringMap.get(CENTURY_DOUBLE_DECADE), ordinalString, RomanNumber.toRoman(century));
    }

    /**
     * Creates a dating string for a half of a century.
     *
     * @param ordinalNumber an ordinal number for a half of a century
     * @param century       a number for a century
     * @return A dating string.
     */
    private static String createHalfCenturyString(Integer ordinalNumber, Integer century)
            throws IllegalArgumentException {
        String[] ordinalStings = {"prima", "seconda"};
        String ordinalString = ordinalStings[ordinalNumber - 1];

        return String.format(modifierStringMap.get(CENTURY_HALF), ordinalString, RomanNumber.toRoman(century));
    }

    /**
     * Creates a dating string for a quarter of a century.
     *
     * @param ordinalNumber an ordinal number for a quarter of a century
     * @param century       a number for a century
     * @return A dating string.
     */
    private static String createQuarterCenturyString(Integer ordinalNumber, Integer century)
            throws IllegalArgumentException {
        String[] ordinalStings = {"primo", "secondo", "terzo", "ultimo"};
        String ordinalString = ordinalStings[ordinalNumber - 1];

        return String.format(modifierStringMap.get(CENTURY_QUARTER), ordinalString, RomanNumber.toRoman(century));
    }

    /**
     * Creates a dating string.
     *
     * @param modifier a modifier
     * @param number   a number for a year or century
     * @return A dating string.
     */
    private static String createString(DatingModifier.Modifier modifier, Integer number)
            throws IllegalArgumentException {
        if (modifier == CENTURY_DECADE || modifier == CENTURY_DOUBLE_DECADE || modifier == CENTURY_HALF
                || modifier == CENTURY_QUARTER) {
            throw new IllegalArgumentException();
        }

        if (DatingValidator.isNumberInvalid(modifier, number)) {
            throw new IllegalArgumentException();
        }

        if (modifier.name().startsWith("CENTURY")) {
            return createCenturyString(modifier, number);
        } else if (modifier.name().startsWith("YEAR")) {
            return createYearString(modifier, number);
        }

        throw new IllegalArgumentException();
    }

    /**
     * Creates a dating string.
     *
     * @param modifier      a modifier
     * @param ordinalNumber an ordinal number for countable parts of a century
     * @param number        a number for a century
     * @return A dating string.
     */
    private static String createString(DatingModifier.Modifier modifier, Integer ordinalNumber, Integer number) {
        if (DatingValidator.isNumberInvalid(modifier, number)) {
            throw new IllegalArgumentException();
        }

        if (DatingValidator.isOrdinalNumberInvalid(modifier, ordinalNumber)
                || DatingValidator.isNumberInvalid(modifier, number)) {
            throw new IllegalArgumentException();
        }

        switch (modifier) {
            case CENTURY_DECADE:
                return createDecadeString(ordinalNumber, number);
            case CENTURY_DOUBLE_DECADE:
                return createDoubleDecadeString(ordinalNumber, number);
            case CENTURY_HALF:
                return createHalfCenturyString(ordinalNumber, number);
            case CENTURY_QUARTER:
                return createQuarterCenturyString(ordinalNumber, number);
        }

        throw new IllegalArgumentException();
    }

    /**
     * Creates a dating string from a dating.
     *
     * @param dating a dating
     * @return A dating string.
     */
    public static String fromDating(Dating dating) {
        DatingModifier.Modifier startModifier = dating.getStartModifier();
        DatingModifier.Modifier endModifier = dating.getEndModifier();
        String startDatingString = null;
        String endDatingString = null;

        if (startModifier == CENTURY_AFTER || startModifier == CENTURY_BEFORE || startModifier == CENTURY_CIRCA
                || startModifier == CENTURY_EXACT || startModifier == CENTURY_FIRST_DECADES
                || startModifier == CENTURY_START || startModifier == CENTURY_END || startModifier == CENTURY_LAST_DECADES
                || startModifier == YEAR_AFTER || startModifier == YEAR_BEFORE || startModifier == YEAR_CIRCA
                || startModifier == YEAR_EXACT) {
            startDatingString = createString(startModifier, dating.getStartParameter1());
        } else if (startModifier == CENTURY_DECADE || startModifier == CENTURY_DOUBLE_DECADE
                || startModifier == CENTURY_HALF || startModifier == CENTURY_QUARTER) {
            startDatingString = createString(startModifier, dating.getStartParameter1(), dating.getStartParameter2());
        }

        if (endModifier == CENTURY_AFTER || endModifier == CENTURY_BEFORE || endModifier == CENTURY_CIRCA
                || endModifier == CENTURY_EXACT || endModifier == CENTURY_FIRST_DECADES
                || endModifier == CENTURY_START || endModifier == CENTURY_END || endModifier == CENTURY_LAST_DECADES
                || endModifier == YEAR_AFTER || endModifier == YEAR_BEFORE || endModifier == YEAR_CIRCA
                || endModifier == YEAR_EXACT) {
            endDatingString = createString(endModifier, dating.getStartParameter1());
        } else if (endModifier == CENTURY_DECADE || endModifier == CENTURY_DOUBLE_DECADE
                || endModifier == CENTURY_HALF || endModifier == CENTURY_QUARTER) {
            endDatingString = createString(endModifier, dating.getStartParameter1(), dating.getStartParameter2());
        }

        if (startDatingString == null) {
            throw new IllegalStateException();
        } else if (endDatingString == null) {
            return startDatingString;
        } else {
            return startDatingString + "–" + endDatingString;
        }
    }
}
