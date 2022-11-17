package leiapp.entity.dating.util;

import leiapp.entity.dating.Dating;
import leiapp.entity.dating.DatingModifier;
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
        modifierStringMap.put(YEAR_AND_FOLLOWING, "%d e segg.");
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

        return datingString;
    }

    /**
     * Creates a dating string.
     *
     * @param singleDating a single dating
     * @return A dating string.
     */
    private static String createString(SingleDating singleDating) {
        DatingModifier.Modifier modifier = singleDating.getModifier();

        if (modifier == NO_DATING) {
            return "s.d.";
        } else if (modifier == CENTURY_EXACT || modifier == CENTURY_FIRST_DECADES || modifier == CENTURY_START
                || modifier == CENTURY_END || modifier == CENTURY_LAST_DECADES || modifier == CENTURY_MIDDLE
                || modifier == YEAR_AND_FOLLOWING || modifier == YEAR_CIRCA || modifier == YEAR_EXACT) {
            return createString(modifier, singleDating.getParam1());
        } else if (modifier == CENTURY_DECADE || modifier == CENTURY_DOUBLE_DECADE || modifier == CENTURY_HALF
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
                return "dopo " + datingString;
            case BEFORE:
                return "ante " + datingString;
            default:
                return datingString;
        }
    }

    /**
     * Creates a dating string from two single datings. Pre-modifiers and modifiers have to be identical.
     *
     * @param singleDating1 a single dating
     * @param singleDating2 another single dating
     * @return A dating string.
     */
    public static String fromSingleDatings1(SingleDating singleDating1, SingleDating singleDating2) {
        DatingModifier.Modifier modifier1 = singleDating1.getModifier();
        DatingModifier.Modifier modifier2 = singleDating1.getModifier();
        DatingModifier.PreModifier preModifier1 = singleDating1.getPreModifier();
        DatingModifier.PreModifier preModifier2 = singleDating1.getPreModifier();
        String datingString;

        if (preModifier1 != preModifier2 || modifier1 != modifier2) {
            throw new IllegalArgumentException();
        }

        if (modifier1 == CENTURY_EXACT) {
            String centuryString1 = RomanNumber.toRoman(singleDating1.getParam1());
            String centuryString2 = RomanNumber.toRoman(singleDating2.getParam1());
            datingString = "secc. " + centuryString1 + "/" + centuryString2;
        } else if (modifier1 == CENTURY_DECADE || modifier1 == CENTURY_DOUBLE_DECADE || modifier1 == CENTURY_HALF
                || modifier1 == CENTURY_QUARTER) {
            String datingString1 = createString(modifier1, singleDating1.getParam1(), singleDating1.getParam2());
            String datingString2 = createString(modifier2, singleDating2.getParam1(), singleDating2.getParam2());
            String ordinalString1 = datingString1.split(" ")[0];
            String ordinalString2 = datingString2.split(" ")[0];
            datingString = ordinalString1 + "/" + ordinalString2 + " "
                    + datingString1.split(" ", 2)[1];
        } else {
            throw new IllegalArgumentException();
        }

        if (preModifier1 == null) return datingString;

        switch (preModifier1) {
            case AFTER:
                return "dopo " + datingString;
            case BEFORE:
                return "ante " + datingString;
            default:
                return datingString;
        }
    }

    /**
     * Creates a dating string from two single datings. Pre-modifiers have to be identical.
     *
     * @param singleDating1 a single dating
     * @param singleDating2 another single dating
     * @return A dating string.
     */
    public static String fromSingleDatings2(SingleDating singleDating1, SingleDating singleDating2) {
        DatingModifier.PreModifier preModifier1 = singleDating1.getPreModifier();
        DatingModifier.PreModifier preModifier2 = singleDating1.getPreModifier();
        String datingString;

        if (preModifier1 != preModifier2) {
            throw new IllegalArgumentException();
        }

        datingString = createString(singleDating1) + "/";
        datingString = datingString + createString(singleDating2);

        if (preModifier1 == null) return datingString;

        switch (preModifier1) {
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
        if (dating.getStart1() == null) {
            throw new IllegalArgumentException();
        }

        String datingString, start1String = fromSingleDating(dating.getStart1()), end1String;

        if (dating.getStart2() != null) {
            DatingModifier.Modifier modifier1 = dating.getStart1().getModifier();
            DatingModifier.Modifier modifier2 = dating.getStart2().getModifier();
            DatingModifier.PreModifier preModifier1 = dating.getStart1().getPreModifier();
            DatingModifier.PreModifier preModifier2 = dating.getStart2().getPreModifier();

            if ((preModifier1 == preModifier2 && modifier1 == modifier2)
                    && (modifier1 == CENTURY_DECADE || modifier1 == CENTURY_DOUBLE_DECADE || modifier1 == CENTURY_HALF
                        || modifier1 == CENTURY_QUARTER)) {
                datingString = fromSingleDatings1(dating.getStart1(), dating.getStart2());
            } else {
                String start2String = fromSingleDating(dating.getStart2());

                if (preModifier1 == preModifier2) {
                    datingString = fromSingleDatings2(dating.getStart1(), dating.getStart2());
                } else {
                    datingString = start1String + "/" + start2String;
                }
            }
        } else {
            datingString = start1String;
        }

        if (dating.getEnd1() != null) {
            end1String = fromSingleDating(dating.getEnd1());

            if (dating.getEnd2() != null) {
                DatingModifier.Modifier modifier1 = dating.getEnd1().getModifier();
                DatingModifier.Modifier modifier2 = dating.getEnd2().getModifier();
                DatingModifier.PreModifier preModifier1 = dating.getEnd1().getPreModifier();
                DatingModifier.PreModifier preModifier2 = dating.getEnd2().getPreModifier();

                if ((preModifier1 == preModifier2 && modifier1 == modifier2)
                        && (modifier1 == CENTURY_DECADE || modifier1 == CENTURY_DOUBLE_DECADE
                            || modifier1 == CENTURY_HALF || modifier1 == CENTURY_QUARTER)) {
                    datingString = datingString + "-" + fromSingleDatings1(dating.getEnd1(), dating.getEnd2());
                } else {
                    String end2String = fromSingleDating(dating.getEnd2());

                    if (preModifier1 == preModifier2) {
                        datingString = datingString + "-" + fromSingleDatings2(dating.getEnd1(), dating.getEnd2());
                    } else {
                        datingString = datingString + "-" + end1String + "/" + end2String;
                    }
                }
            } else {
                datingString = datingString + "-" + end1String;
            }
        }

        return datingString;
    }
}
