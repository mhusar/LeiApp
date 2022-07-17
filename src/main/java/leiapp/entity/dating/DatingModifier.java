package leiapp.entity.dating;

import leiapp.entity.dating.util.DatingValidator;
import leiapp.entity.dating.util.StartYearComputer;
import leiapp.util.Pair;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * A class representing modifiers of datings.
 */
public class DatingModifier {
    /**
     * A list representing the sequence of dating modifiers.
     */
    private final static List<String> modifiers = new ArrayList<>();

    /**
     * A map with a length for each modifier (start year + length = end year).
     */
    private final static Map<String, Integer> modifierLengths = new HashMap<>();

    /**
     * Dopo sec. XX.
     */
    public static final String CENTURY_AFTER = "CENTURY_AFTER";

    /**
     * Ante sec. XX.
     */
    public static final String CENTURY_BEFORE = "CENTURY_BEFORE";

    /**
     * Sec. XX ca.
     */
    public static final String CENTURY_CIRCA = "CENTURY_CIRCA";

    /**
     * Primo decennio sec. XX.
     */
    public static final String CENTURY_DECADE = "CENTURY_DECADE";

    /**
     * Primo ventennio sec. XX.
     */
    public static final String CENTURY_DOUBLE_DECADE = "CENTURY_DOUBLE_DECADE";

    /**
     * Fine sec. XX.
     */
    public static final String CENTURY_END = "CENTURY_END";

    /**
     * Sec. XX.
     */
    public static final String CENTURY_EXACT = "CENTURY_EXACT";

    /**
     * Primi decenni sec. XX.
     */
    public static final String CENTURY_FIRST_DECADES = "CENTURY_FIRST_DECADES";

    /**
     * Prima metà sec. XX.
     */
    public static final String CENTURY_HALF = "CENTURY_HALF";

    /**
     * Ultimi decenni sec. XX.
     */
    public static final String CENTURY_LAST_DECADES = "CENTURY_LAST_DECADES";

    /**
     * Primo quarto sec. XX.
     */
    public static final String CENTURY_QUARTER = "CENTURY_QUARTER";

    /**
     * Inizio sec. XX.
     */
    public static final String CENTURY_START = "CENTURY_START";

    /**
     * Dopo 1984.
     */
    public static final String YEAR_AFTER = "YEAR_AFTER";

    /**
     * Ante 1984.
     */
    public static final String YEAR_BEFORE = "YEAR_BEFORE";

    /**
     * 1984 ca.
     */
    public static final String YEAR_CIRCA = "YEAR_CIRCA";

    /**
     * 1984.
     */
    public static final String YEAR_EXACT = "YEAR_EXACT";

    static {
        modifiers.add(YEAR_EXACT);
        modifiers.add(YEAR_BEFORE);
        modifiers.add(YEAR_CIRCA);
        modifiers.add(YEAR_AFTER);
        modifiers.add(CENTURY_EXACT);
        modifiers.add(CENTURY_START);
        modifiers.add(CENTURY_END);
        modifiers.add(CENTURY_DECADE);
        modifiers.add(CENTURY_DOUBLE_DECADE);
        modifiers.add(CENTURY_QUARTER);
        modifiers.add(CENTURY_FIRST_DECADES);
        modifiers.add(CENTURY_LAST_DECADES);
        modifiers.add(CENTURY_HALF);
        modifiers.add(CENTURY_BEFORE);
        modifiers.add(CENTURY_CIRCA);
        modifiers.add(CENTURY_AFTER);

        modifierLengths.put(CENTURY_AFTER, 50);
        modifierLengths.put(CENTURY_BEFORE, 50);
        modifierLengths.put(CENTURY_CIRCA, 150);
        modifierLengths.put(CENTURY_DECADE, 10);
        modifierLengths.put(CENTURY_DOUBLE_DECADE, 20);
        modifierLengths.put(CENTURY_END, 5);
        modifierLengths.put(CENTURY_EXACT, 100);
        modifierLengths.put(CENTURY_FIRST_DECADES, 30);
        modifierLengths.put(CENTURY_HALF, 50);
        modifierLengths.put(CENTURY_LAST_DECADES, 30);
        modifierLengths.put(CENTURY_QUARTER, 25);
        modifierLengths.put(CENTURY_START, 5);
        modifierLengths.put(YEAR_AFTER, 5);
        modifierLengths.put(YEAR_BEFORE, 5);
        modifierLengths.put(YEAR_CIRCA, 10);
        modifierLengths.put(YEAR_EXACT, 1);
    }

    /**
     * Available modifiers for datings.
     */
    public enum Modifier {
        CENTURY_AFTER, CENTURY_BEFORE, CENTURY_CIRCA, CENTURY_DECADE, CENTURY_DOUBLE_DECADE, CENTURY_END, CENTURY_EXACT,
        CENTURY_FIRST_DECADES, CENTURY_HALF, CENTURY_LAST_DECADES, CENTURY_QUARTER, CENTURY_START,
        YEAR_AFTER, YEAR_BEFORE, YEAR_CIRCA, YEAR_EXACT
    }

    /**
     * Returns the order index of a modifier.
     *
     * @param modifier a modifier
     * @return An integer.
     */
    public static int getModifierIndex(Modifier modifier) {
        return modifiers.indexOf(modifier.name());
    }

    /**
     * Computes the range of a modifier from start to end.
     *
     * @param modifier a modifier
     * @param number   a number for a year or a century
     * @return A range of years.
     */
    public static Pair<Integer, Integer> computeModifierRange(Modifier modifier, Integer number) {
        if (modifier == Modifier.CENTURY_DECADE || modifier == Modifier.CENTURY_DOUBLE_DECADE
                || modifier == Modifier.CENTURY_HALF || modifier == Modifier.CENTURY_QUARTER) {
            throw new IllegalArgumentException();
        }

        if (DatingValidator.isNumberInvalid(modifier, number)) {
            throw new IllegalArgumentException();
        }

        int startYear = StartYearComputer.computeYear(modifier, number);
        int length = modifierLengths.get(modifier.name());

        return new Pair<>(startYear, startYear + length - 1);
    }

    /**
     * Computes the range of a modifier from start to end.
     *
     * @param modifier      a modifier
     * @param ordinalNumber an ordinal number for countable parts of a century
     * @param number        a number for a century
     * @return A range of years.
     */
    public static Pair<Integer, Integer> computeModifierRange(Modifier modifier, Integer ordinalNumber,
                                                              Integer number) {
        if (modifier != Modifier.CENTURY_DECADE && modifier != Modifier.CENTURY_DOUBLE_DECADE
                && modifier != Modifier.CENTURY_HALF && modifier != Modifier.CENTURY_QUARTER) {
            throw new IllegalArgumentException();
        }

        if (DatingValidator.isOrdinalNumberInvalid(modifier, ordinalNumber)
                || DatingValidator.isNumberInvalid(modifier, number)) {
            throw new IllegalArgumentException();
        }

        int startYear = StartYearComputer.computeYear(modifier, ordinalNumber, number);
        int length = modifierLengths.get(modifier.name());

        return new Pair<>(startYear, startYear + length - 1);
    }
}
