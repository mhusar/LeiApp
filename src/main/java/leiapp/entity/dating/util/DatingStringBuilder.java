package leiapp.entity.dating.util;

import leiapp.entity.dating.DatingModifier;
import leiapp.entity.dating.Dating;
import leiapp.entity.dating.SingleDating;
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
        modifierStringMap.put(CENTURY_MIDDLE, "metà sec. %s");
        modifierStringMap.put(CENTURY_LAST_DECADES, "ultimi decenni sec. %s");
        modifierStringMap.put(CENTURY_QUARTER, "%s quarto sec. %s");
        modifierStringMap.put(CENTURY_START, "inizio sec. %s");
        modifierStringMap.put(YEAR_AFTER, "dopo %d");
        modifierStringMap.put(YEAR_AND_FOLLOWING, "%d e segg.");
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
    private static String createString(DatingModifier.PreModifier preModifier, DatingModifier.Modifier modifier,
                                       Integer number)
            throws IllegalArgumentException {
        String datingString = null;

        if (modifier == CENTURY_DECADE || modifier == CENTURY_DOUBLE_DECADE || modifier == CENTURY_HALF
                || modifier == CENTURY_QUARTER) {
            throw new IllegalArgumentException();
        }

        if (DatingValidator.isNumberInvalid(modifier, number)) {
            throw new IllegalArgumentException();
        }

        if (modifier.name().startsWith("CENTURY")) {
            datingString = createCenturyString(modifier, number);
        } else if (modifier.name().startsWith("YEAR")) {
            datingString = createYearString(modifier, number);
        }

        if (preModifier == null) return datingString;

        switch (preModifier) {
            case AFTER:
                return "dopo " + datingString;
            case BEFORE:
                return "ante " + datingString;
            default:
                return datingString;
        }
    }

    /**
     * Creates a dating string.
     *
     * @param modifier      a modifier
     * @param ordinalNumber an ordinal number for countable parts of a century
     * @param number        a number for a century
     * @return A dating string.
     */
    private static String createString(DatingModifier.PreModifier preModifier, DatingModifier.Modifier modifier,
                                       Integer ordinalNumber, Integer number) {
        String datingString = null;

        if (DatingValidator.isNumberInvalid(modifier, number)) {
            throw new IllegalArgumentException();
        }

        if (DatingValidator.isOrdinalNumberInvalid(modifier, ordinalNumber)
                || DatingValidator.isNumberInvalid(modifier, number)) {
            throw new IllegalArgumentException();
        }

        switch (modifier) {
            case CENTURY_DECADE:
                datingString = createDecadeString(ordinalNumber, number);
                break;
            case CENTURY_DOUBLE_DECADE:
                datingString = createDoubleDecadeString(ordinalNumber, number);
                break;
            case CENTURY_HALF:
                datingString = createHalfCenturyString(ordinalNumber, number);
                break;
            case CENTURY_QUARTER:
                datingString = createQuarterCenturyString(ordinalNumber, number);
                break;
        }

        if (preModifier == null) return datingString;

        switch (preModifier) {
            case AFTER:
                return "dopo " + datingString;
            case BEFORE:
                return "ante " + datingString;
            default:
                return datingString;
        }
    }

    /**
     * Creates a dating string from a dating.
     *
     * @param dating a dating
     * @return A dating string.
     */
    public static String fromDating(Dating dating) {
        String datingString;

        if (dating.getStart1() == null) {
            throw new IllegalArgumentException();
        }

        datingString = fromSingleDating(dating.getStart1());

        if (dating.getStart2() != null) {
            datingString = datingString + '/' + fromSingleDating(dating.getStart2());
        }

        if (dating.getEnd1() != null) {
            if (dating.getEnd2() != null) {
                datingString = '-' + fromSingleDating(dating.getEnd1()) + '/' + fromSingleDating(dating.getEnd2());
            } else {
                datingString = '-' + fromSingleDating(dating.getEnd1());
            }
        }

        return datingString;
    }

    /**
     * Creates a dating string from a single dating.
     *
     * @param singleDating a single dating
     * @return A dating string.
     */
    public static String fromSingleDating(SingleDating singleDating) {
        DatingModifier.PreModifier preModifier = singleDating.getPreModifier();
        DatingModifier.Modifier modifier = singleDating.getModifier();
        String datingString = null;

        if (modifier == CENTURY_AFTER || modifier == CENTURY_BEFORE || modifier == CENTURY_CIRCA
                || modifier == CENTURY_EXACT || modifier == CENTURY_FIRST_DECADES || modifier == CENTURY_START
                || modifier == CENTURY_END || modifier == CENTURY_LAST_DECADES || modifier == CENTURY_MIDDLE
                || modifier == YEAR_AFTER || modifier == YEAR_AND_FOLLOWING || modifier == YEAR_BEFORE
                || modifier == YEAR_CIRCA || modifier == YEAR_EXACT) {
            datingString = createString(preModifier, modifier, singleDating.getParam1());
        } else if (modifier == CENTURY_DECADE || modifier == CENTURY_DOUBLE_DECADE || modifier == CENTURY_HALF
                || modifier == CENTURY_QUARTER) {
            datingString = createString(preModifier, modifier, singleDating.getParam1(), singleDating.getParam2());
        }

        return datingString;
    }
}
