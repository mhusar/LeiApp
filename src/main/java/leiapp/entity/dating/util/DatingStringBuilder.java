package leiapp.entity.dating.util;

import leiapp.entity.dating.Dating;
import leiapp.entity.dating.DatingModifier;
import leiapp.entity.dating.SingleDating;
import leiapp.util.RomanNumber;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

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
        modifierStringMap.put(CENTURY_DECADE, "%s decennio sec. %s");
        modifierStringMap.put(CENTURY_DOUBLE, "secc. %s e %s");
        modifierStringMap.put(CENTURY_DOUBLE_DECADE, "%s ventennio sec. %s");
        modifierStringMap.put(CENTURY_END, "fine sec. %s");
        modifierStringMap.put(CENTURY_EXACT, "sec. %s");
        modifierStringMap.put(CENTURY_FIRST_DECADES, "primi decenni sec. %s");
        modifierStringMap.put(CENTURY_HALF, "%s metà sec. %s");
        modifierStringMap.put(CENTURY_MIDDLE, "metà sec. %s");
        modifierStringMap.put(CENTURY_LAST_DECADES, "ultimi decenni sec. %s");
        modifierStringMap.put(CENTURY_NOT_BEFORE, "non prima del sec. %s");
        modifierStringMap.put(CENTURY_QUARTER, "%s quarto sec. %s");
        modifierStringMap.put(CENTURY_START, "inizio sec. %s");
        modifierStringMap.put(YEAR_AND_FOLLOWING, "%d e segg.");
        modifierStringMap.put(YEAR_CIRCA, "%d ca.");
        modifierStringMap.put(YEAR_EXACT, "%d");
        modifierStringMap.put(YEAR_SINCE, "dal %d");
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
     * Creates a dating string for alternative decades of a century.
     *
     * @param ordinalNumber1 an ordinal number for a decade
     * @param ordinalNumber2 another ordinal number for a decade
     * @param century        a number for a century
     * @return A dating string.
     */
    private static String createDecadesString(Integer ordinalNumber1, Integer ordinalNumber2, Integer century)
            throws IllegalArgumentException {
        String[] ordinalStings = {"primo", "secondo", "terzo", "quarto", "quinto", "sesto", "settimo", "ottavo",
                "penultimo", "ultimo"};
        String ordinalString1 = ordinalStings[ordinalNumber1 - 1];
        String ordinalString2 = ordinalStings[ordinalNumber2 - 1];
        String ordinalString = ordinalString1 + "/" + ordinalString2;

        return String.format(modifierStringMap.get(CENTURY_DECADE), ordinalString, RomanNumber.toRoman(century));
    }

    /**
     * Creates a dating string for two centuries.
     *
     * @param century1       a number for a century
     * @param century2       a number for another century
     * @return A dating string.
     */
    private static String createDoubleCenturyString(Integer century1, Integer century2)
            throws IllegalArgumentException {

        return String.format(modifierStringMap.get(CENTURY_DOUBLE), RomanNumber.toRoman(century1),
                RomanNumber.toRoman(century2));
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
     * Creates a dating string for alternative double-decades of a century.
     *
     * @param ordinalNumber1 an ordinal number for a decade
     * @param ordinalNumber2 another ordinal number for a decade
     * @param century        a number for a century
     * @return A dating string.
     */
    private static String createDoubleDecadesString(Integer ordinalNumber1, Integer ordinalNumber2, Integer century)
            throws IllegalArgumentException {
        String[] ordinalStings = {"primo", "secondo", "terzo", "penultimo", "ultimo"};
        String ordinalString1 = ordinalStings[ordinalNumber1 - 1];
        String ordinalString2 = ordinalStings[ordinalNumber2 - 1];
        String ordinalString = ordinalString1 + "/" + ordinalString2;

        return String.format(modifierStringMap.get(CENTURY_DOUBLE_DECADE), ordinalString, RomanNumber.toRoman(century));
    }

    /**
     * Creates a dating string for a half of a century.
     *
     * @param ordinalNumber an ordinal number for a half of a century
     * @param century       a number for a century
     * @return A dating string.
     */
    private static String createHalfOfCenturyString(Integer ordinalNumber, Integer century)
            throws IllegalArgumentException {
        String[] ordinalStings = {"prima", "seconda"};
        String ordinalString = ordinalStings[ordinalNumber - 1];

        return String.format(modifierStringMap.get(CENTURY_HALF), ordinalString, RomanNumber.toRoman(century));
    }

    /**
     * Creates a dating string for alternative halfves of a century.
     *
     * @param ordinalNumber1 an ordinal number for a decade
     * @param ordinalNumber2 another ordinal number for a decade
     * @param century        a number for a century
     * @return A dating string.
     */
    private static String createHalvesOfCenturyString(Integer ordinalNumber1, Integer ordinalNumber2, Integer century)
            throws IllegalArgumentException {
        String[] ordinalStings = {"prima", "seconda"};
        String ordinalString1 = ordinalStings[ordinalNumber1 - 1];
        String ordinalString2 = ordinalStings[ordinalNumber2 - 1];
        String ordinalString = ordinalString1 + "/" + ordinalString2;

        return String.format(modifierStringMap.get(CENTURY_HALF), ordinalString, RomanNumber.toRoman(century));
    }

    /**
     * Creates a dating string for a quarter of a century.
     *
     * @param ordinalNumber an ordinal number for a quarter of a century
     * @param century       a number for a century
     * @return A dating string.
     */
    private static String createQuarterOfCenturyString(Integer ordinalNumber, Integer century)
            throws IllegalArgumentException {
        String[] ordinalStings = {"primo", "secondo", "terzo", "ultimo"};
        String ordinalString = ordinalStings[ordinalNumber - 1];

        return String.format(modifierStringMap.get(CENTURY_QUARTER), ordinalString, RomanNumber.toRoman(century));
    }

    /**
     * Creates a dating string for alternative quarters of a century.
     *
     * @param ordinalNumber1 an ordinal number for a decade
     * @param ordinalNumber2 another ordinal number for a decade
     * @param century        a number for a century
     * @return A dating string.
     */
    private static String createQuartersOfCenturyString(Integer ordinalNumber1, Integer ordinalNumber2, Integer century)
            throws IllegalArgumentException {
        String[] ordinalStings = {"primo", "secondo", "terzo", "ultimo"};
        String ordinalString1 = ordinalStings[ordinalNumber1 - 1];
        String ordinalString2 = ordinalStings[ordinalNumber2 - 1];
        String ordinalString = ordinalString1 + "/" + ordinalString2;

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

        return datingString;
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
                return createHalfOfCenturyString(ordinalNumber, number);
            case CENTURY_QUARTER:
                return createQuarterOfCenturyString(ordinalNumber, number);
        }

        throw new IllegalArgumentException();
    }

    /**
     * Creates a dating string.
     *
     * @param modifier       a modifier
     * @param ordinalNumber1 an ordinal number for countable parts of a century
     * @param ordinalNumber2 another ordinal number for countable parts of a century
     * @param number         a number for a century
     * @return A dating string.
     */
    private static String createString(DatingModifier.Modifier modifier, Integer ordinalNumber1, Integer ordinalNumber2,
                                       Integer number) {
        if (DatingValidator.isOrdinalNumberInvalid(modifier, ordinalNumber1)
                || DatingValidator.isOrdinalNumberInvalid(modifier, ordinalNumber2)) {
            throw new IllegalArgumentException();
        }

        switch (modifier) {
            case CENTURY_DECADE:
                return createDecadesString(ordinalNumber1, ordinalNumber2, number);
            case CENTURY_DOUBLE_DECADE:
                return createDoubleDecadesString(ordinalNumber1, ordinalNumber2, number);
            case CENTURY_HALF:
                return createHalvesOfCenturyString(ordinalNumber1, ordinalNumber2, number);
            case CENTURY_QUARTER:
                return createQuartersOfCenturyString(ordinalNumber1, ordinalNumber2, number);
        }

        throw new IllegalArgumentException();
    }

    /**
     * Creates a dating string.
     *
     * @param singleDating a single dating
     * @return A dating string.
     */
    private static String createString(SingleDating singleDating) {
        DatingModifier.Modifier modifier = singleDating.getModifier();

        if (modifier == ACCORDING_TO_SOURCE) {
            return "[secondo fonte]";
        } else if (modifier == NO_DATING) {
            return "s.d.";
        } else if (modifier == NOT_CLEAR) {
            return "[non univoca]";
        } else if (modifier == CENTURY_DOUBLE) {
            return createDoubleCenturyString(singleDating.getParam1(), singleDating.getParam2());
        } else if (modifier == CENTURY_EXACT || modifier == CENTURY_FIRST_DECADES || modifier == CENTURY_START
                || modifier == CENTURY_END || modifier == CENTURY_LAST_DECADES || modifier == CENTURY_MIDDLE
                || modifier == CENTURY_NOT_BEFORE || modifier == YEAR_AND_FOLLOWING || modifier == YEAR_CIRCA
                || modifier == YEAR_EXACT || modifier == YEAR_SINCE) {
            return createString(modifier, singleDating.getParam1());
        } else if (modifier == CENTURY_DECADE  || modifier == CENTURY_DOUBLE_DECADE || modifier == CENTURY_HALF
                || modifier == CENTURY_QUARTER) {
            return createString(modifier, singleDating.getParam1(), singleDating.getParam2());
        } else {
            throw new IllegalArgumentException();
        }
    }

    /**
     * Creates a dating string from a single dating.
     *
     * @param singleDating a single dating
     * @return A dating string.
     */
    public static String fromSingleDating(SingleDating singleDating) {
        DatingModifier.PreModifier preModifier = singleDating.getPreModifier();
        String datingString = createString(singleDating);

        if (preModifier == null) return datingString;

        switch (preModifier) {
            case AFTER:
                return "dopo il " + datingString;
            case BEFORE1:
                return "ante " + datingString;
            case BEFORE2:
                return "prima del " + datingString;
            default:
                return datingString;
        }
    }

    /**
     * Creates a dating string from two alternative single datings.
     *
     * - Pre-modifiers and modifiers have to be equal.
     * - Ordinal numbers unequal, numbers equal.
     * - Modifiers must be on of CENTURY_DECADE, CENTURY_DOUBLE_DECADE, CENTURY_HALF, or CENTURY_QUARTER.
     *
     * Example: primo/secondo quarto sec. XX.
     *
     * @param singleDating1 a single dating
     * @param singleDating2 another single dating
     * @return A dating string or null.
     */
    public static String fromSingleDatingOrSingleDating1(SingleDating singleDating1, SingleDating singleDating2) {
        DatingModifier.Modifier modifier1 = singleDating1.getModifier();
        DatingModifier.Modifier modifier2 = singleDating2.getModifier();
        DatingModifier.PreModifier preModifier1 = singleDating1.getPreModifier();
        DatingModifier.PreModifier preModifier2 = singleDating2.getPreModifier();
        Integer ordinalNumber1 = singleDating1.getParam1();
        Integer ordinalNumber2 = singleDating2.getParam1();
        Integer number1 = singleDating1.getParam2();
        Integer number2 = singleDating2.getParam2();
        String datingString;

        if (!(preModifier1 == preModifier2 && modifier1 == modifier2)) {
            return null;
        }

        if (!(!Objects.equals(ordinalNumber1, ordinalNumber2) && Objects.equals(number1, number2))) {
            return null;
        }

        if (modifier1 == CENTURY_DECADE || modifier1 == CENTURY_DOUBLE_DECADE || modifier1 == CENTURY_HALF
                || modifier1 == CENTURY_QUARTER) {
            datingString = createString(modifier1, ordinalNumber1, ordinalNumber2, number1);
        } else {
            return null;
        }

        if (preModifier1 == null) return datingString;

        switch (preModifier1) {
            case AFTER:
                return "dopo il " + datingString;
            case BEFORE1:
                return "ante " + datingString;
            case BEFORE2:
                return "prima del " + datingString;
            default:
                return datingString;
        }
    }

    /**
     * Creates a dating string from two alternative single datings.
     *
     * - Pre-modifiers and modifiers have to be equal.
     * - Modifier must be CENTURY_EXACT.
     *
     * Example: ante secc. XIV/XV.
     *
     * @param singleDating1 a single dating
     * @param singleDating2 another single dating
     * @return A dating string or null.
     */
    public static String fromSingleDatingOrSingleDating2(SingleDating singleDating1, SingleDating singleDating2) {
        DatingModifier.Modifier modifier1 = singleDating1.getModifier();
        DatingModifier.Modifier modifier2 = singleDating2.getModifier();
        DatingModifier.PreModifier preModifier1 = singleDating1.getPreModifier();
        DatingModifier.PreModifier preModifier2 = singleDating2.getPreModifier();
        String datingString;

        if (preModifier1 != preModifier2 || modifier1 != modifier2) {
            return null;
        }

        if (modifier1 == CENTURY_EXACT) {
            String centuryString1 = RomanNumber.toRoman(singleDating1.getParam1());
            String centuryString2 = RomanNumber.toRoman(singleDating2.getParam1());
            datingString = "secc. " + centuryString1 + "/" + centuryString2;
        } else {
            return null;
        }

        if (preModifier1 == null) return datingString;

        switch (preModifier1) {
            case AFTER:
                return "dopo il " + datingString;
            case BEFORE1:
                return "ante " + datingString;
            case BEFORE2:
                return "prima del " + datingString;
            default:
                return datingString;
        }
    }

    /**
     * Creates a dating string from two alternative single datings.
     *
     * - Pre-modifiers have to be equal, modifiers unequal.
     *
     * Example: ante fine sec. XI/inizio sec. XII.
     *
     * @param singleDating1 a single dating
     * @param singleDating2 another single dating
     * @return A dating string or null.
     */
    public static String fromSingleDatingOrSingleDating3(SingleDating singleDating1, SingleDating singleDating2) {
        DatingModifier.Modifier modifier1 = singleDating1.getModifier();
        DatingModifier.Modifier modifier2 = singleDating2.getModifier();
        DatingModifier.PreModifier preModifier1 = singleDating1.getPreModifier();
        DatingModifier.PreModifier preModifier2 = singleDating2.getPreModifier();
        String datingString;

        if (preModifier1 != preModifier2 || modifier1 == modifier2) {
            return null;
        }

        datingString = createString(singleDating1) + "/";
        datingString = datingString + createString(singleDating2);

        if (preModifier1 == null) return datingString;

        switch (preModifier1) {
            case AFTER:
                return "dopo il " + datingString;
            case BEFORE1:
                return "ante " + datingString;
            case BEFORE2:
                return "prima del " + datingString;
            default:
                return datingString;
        }
    }

    /**
     * Creates a dating string from two alternative single datings.
     *
     * @param singleDating1 a single dating
     * @param singleDating2 another single dating
     * @return A dating string or null.
     */
    public static String fromSingleDatingOrSingleDatings(SingleDating singleDating1, SingleDating singleDating2) {
        String datingString;

        if ((datingString = fromSingleDatingOrSingleDating1(singleDating1, singleDating2)) != null) {
            return datingString;
        } else if ((datingString = fromSingleDatingOrSingleDating2(singleDating1, singleDating2)) != null) {
            return datingString;
        } else if ((datingString = fromSingleDatingOrSingleDating3(singleDating1, singleDating2)) != null) {
            return datingString;
        }

        return null;
    }

    /**
     * Creates a dating string from two single datings (from-to).
     *
     * - Modifier must be CENTURY_EXACT.
     * - There should be no pre-modifier.
     *
     * Example: ante fine sec. XI/inizio sec. XII.
     *
     * @param singleDating1 a single dating
     * @param singleDating2 another single dating
     * @return A dating string or null.
     */
    public static String fromSingleDatingToSingleDating(SingleDating singleDating1, SingleDating singleDating2) {
        DatingModifier.Modifier modifier1 = singleDating1.getModifier();
        DatingModifier.Modifier modifier2 = singleDating2.getModifier();
        DatingModifier.PreModifier preModifier1 = singleDating1.getPreModifier();
        DatingModifier.PreModifier preModifier2 = singleDating2.getPreModifier();
        String datingString;

        if (preModifier1 != null || preModifier2 != null || modifier1 != CENTURY_EXACT || modifier2 != CENTURY_EXACT) {
            return null;
        }

        String centuryString1 = RomanNumber.toRoman(singleDating1.getParam1());
        String centuryString2 = RomanNumber.toRoman(singleDating2.getParam1());
        datingString = "secc. " + centuryString1 + "-" + centuryString2;

        return datingString;
    }

    /**
     * Creates a dating string from a dating.
     *
     * @param dating a dating
     * @return A dating string.
     */
    public static String fromDating(Dating dating) {
        String startString, endString = null, datingString;

        SingleDating start1 = dating.getStart1(), start2 = dating.getStart2(), end1 = dating.getEnd1(),
                end2 = dating.getEnd2();

        if (start1 == null) {
            throw new IllegalArgumentException();
        }

        if (start2 != null) { // start1 + start2
            startString = fromSingleDatingOrSingleDatings(start1, start2);

            if (startString == null) {
                startString = fromSingleDating(start1) + "/" + fromSingleDating(start2);
            }
        } else { // start1
            startString = fromSingleDating(start1);
        }

        if (end1 != null && end2 != null) { // end1 + end2
            endString =  fromSingleDatingOrSingleDatings(end1, end2);

            if (endString == null) {
                endString = fromSingleDating(end1) + "/" + fromSingleDating(end2);
            }
        } else if (end1 != null) { // end1
            endString = fromSingleDating(end1);
        }

        if (endString != null) { // start + end
            datingString = startString + "-" + endString;
        } else { // start
            datingString = startString;
        }

        // try to optimize the dating string and overwrite it
        if (start2 == null && end1 != null && end2 == null) { // start1 + end1
            String fromToDatingString = fromSingleDatingToSingleDating(start1, end1);

            if (fromToDatingString != null) {
                datingString = fromToDatingString;
            }
        }

        if (dating.getIsUncertain()) {
            datingString = datingString + " (?)";
        }

        return datingString;
    }
}
