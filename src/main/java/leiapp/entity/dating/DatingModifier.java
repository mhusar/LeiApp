package leiapp.entity.dating;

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
     * A map with a number of years for each modifier (start year + number = end year).
     */
    private final static Map<String, Integer> modifierYears = new HashMap<>();

    /**
     * A map with a number of years for each modifier (end year = start year - 1; start year = start year - number).
     */
    private final static Map<String, Integer> preModifierYears = new HashMap<>();

    /**
     * Dopo. Modifier used to modify normal modifiers.
     */
    public static final String AFTER = "AFTER";

    /**
     * Ante. Modifier used to modify normal modifiers.
     */
    public static final String BEFORE = "BEFORE";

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
     * Metà sec. XX.
     */
    public static final String CENTURY_MIDDLE = "CENTURY_MIDDLE";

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
     * 1991 e segg.
     */
    public static final String YEAR_AND_FOLLOWING = "YEAR_AND_FOLLOWING";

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
        modifiers.add(YEAR_AND_FOLLOWING);
        modifiers.add(YEAR_BEFORE);
        modifiers.add(YEAR_CIRCA);
        modifiers.add(YEAR_AFTER);
        modifiers.add(CENTURY_EXACT);
        modifiers.add(CENTURY_START);
        modifiers.add(CENTURY_END);
        modifiers.add(CENTURY_DECADE);
        modifiers.add(CENTURY_DOUBLE_DECADE);
        modifiers.add(CENTURY_MIDDLE);
        modifiers.add(CENTURY_QUARTER);
        modifiers.add(CENTURY_FIRST_DECADES);
        modifiers.add(CENTURY_LAST_DECADES);
        modifiers.add(CENTURY_HALF);
        modifiers.add(CENTURY_BEFORE);
        modifiers.add(CENTURY_CIRCA);
        modifiers.add(CENTURY_AFTER);

        modifierYears.put(CENTURY_AFTER, 50);
        modifierYears.put(CENTURY_BEFORE, 50);
        modifierYears.put(CENTURY_CIRCA, 150);
        modifierYears.put(CENTURY_DECADE, 10);
        modifierYears.put(CENTURY_DOUBLE_DECADE, 20);
        modifierYears.put(CENTURY_END, 5);
        modifierYears.put(CENTURY_EXACT, 100);
        modifierYears.put(CENTURY_FIRST_DECADES, 30);
        modifierYears.put(CENTURY_HALF, 50);
        modifierYears.put(CENTURY_LAST_DECADES, 30);
        modifierYears.put(CENTURY_MIDDLE, 20);
        modifierYears.put(CENTURY_QUARTER, 25);
        modifierYears.put(CENTURY_START, 5);
        modifierYears.put(YEAR_AFTER, 5);
        modifierYears.put(YEAR_AND_FOLLOWING, 5);
        modifierYears.put(YEAR_BEFORE, 5);
        modifierYears.put(YEAR_CIRCA, 10);
        modifierYears.put(YEAR_EXACT, 1);
    }

    /**
     * Available modifiers for datings.
     */
    public enum Modifier {
        CENTURY_AFTER, CENTURY_BEFORE, CENTURY_CIRCA, CENTURY_DECADE, CENTURY_DOUBLE_DECADE, CENTURY_END, CENTURY_EXACT,
        CENTURY_FIRST_DECADES, CENTURY_HALF, CENTURY_LAST_DECADES, CENTURY_MIDDLE, CENTURY_QUARTER, CENTURY_START,
        YEAR_AFTER, YEAR_AND_FOLLOWING, YEAR_BEFORE, YEAR_CIRCA, YEAR_EXACT
    }

    /**
     * Modifiers applied to normal modifiers.
     */
    public enum PreModifier {
        AFTER, BEFORE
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
     * Returns the number of years a dating with a modifier has.
     *
     * @param modifier a modifier
     * @return A year number.
     */
    public static int getModifierYears(Modifier modifier) {
        return modifierYears.get(modifier.name());
    }
}
