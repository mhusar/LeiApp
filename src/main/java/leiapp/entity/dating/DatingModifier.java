package leiapp.entity.dating;

import java.util.*;

/**
 * A class representing modifiers of datings.
 */
public class DatingModifier {
    /**
     * A list representing the ordered sequence of dating modifiers.
     */
    private final static List<String> modifiers = new ArrayList<>();

    /**
     * A list of modifiers allowed. Ordered for humans.
     */
    public final static List<Modifier> allowedModifiers = new ArrayList<>();

    /**
     * A map with a number of years for each modifier (start year + number = end year).
     */
    private final static Map<String, Integer> modifierYears = new HashMap<>();

    /**
     * A list of pre-modifiers ordered for humans.
     */
    public final static List<PreModifier> preModifiersOrdered = new ArrayList<>();

    /**
     * [secondo fonte].
     */
    public static final String ACCORDING_TO_SOURCE = "ACCORDING_TO_SOURCE";

    /**
     * Primo decennio sec. XX.
     */
    public static final String CENTURY_DECADE = "CENTURY_DECADE";

    /**
     * Secc. XIII e XV.
     */
    public static final String CENTURY_DOUBLE = "CENTURY_DOUBLE";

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
     * Non prima del sec. XX.
     */
    public static final String CENTURY_NOT_BEFORE = "CENTURY_NOT_BEFORE";

    /**
     * Primo quarto sec. XX.
     */
    public static final String CENTURY_QUARTER = "CENTURY_QUARTER";

    /**
     * Inizio sec. XX.
     */
    public static final String CENTURY_START = "CENTURY_START";

    /**
     * [non univoca].
     */
    public static final String NOT_CLEAR = "NOT_CLEAR";

    /**
     * S.d.
     */
    public static final String NO_DATING = "NO_DATING";

    /**
     * 1991 e segg.
     */
    public static final String YEAR_AND_FOLLOWING = "YEAR_AND_FOLLOWING";

    /**
     * 1984 ca.
     */
    public static final String YEAR_CIRCA = "YEAR_CIRCA";

    /**
     * 1984.
     */
    public static final String YEAR_EXACT = "YEAR_EXACT";

    /**
     * Dal 1992.
     */
    public static final String YEAR_SINCE = "YEAR_SINCE";

    static {
        allowedModifiers.addAll(Arrays.asList(Modifier.YEAR_EXACT, Modifier.YEAR_CIRCA, Modifier.YEAR_SINCE,
                Modifier.YEAR_AND_FOLLOWING, Modifier.CENTURY_EXACT, Modifier.CENTURY_NOT_BEFORE,
                Modifier.CENTURY_DOUBLE, Modifier.CENTURY_START, Modifier.CENTURY_FIRST_DECADES,
                Modifier.CENTURY_MIDDLE, Modifier.CENTURY_END, Modifier.CENTURY_LAST_DECADES, Modifier.CENTURY_DECADE,
                Modifier.CENTURY_DOUBLE_DECADE, Modifier.CENTURY_QUARTER, Modifier.CENTURY_HALF));
        // these modifiers are removed from the list:
        // Modifier.NO_DATING
        // Modifier.NOT_CLEAR
        // Modifier.ACCORDING_TO_SOURCE

        preModifiersOrdered.addAll(Arrays.asList(PreModifier.BEFORE1, PreModifier.BEFORE2, PreModifier.AFTER));

        modifiers.add(CENTURY_MIDDLE); // the middle of a century is on the edge between 50 and 51
        modifiers.add(YEAR_EXACT);
        modifiers.add(YEAR_CIRCA);
        modifiers.add(YEAR_AND_FOLLOWING);
        modifiers.add(YEAR_SINCE);
        modifiers.add(CENTURY_START);
        modifiers.add(CENTURY_END);
        modifiers.add(CENTURY_DECADE);
        modifiers.add(CENTURY_DOUBLE_DECADE);
        modifiers.add(CENTURY_QUARTER);
        modifiers.add(CENTURY_FIRST_DECADES);
        modifiers.add(CENTURY_LAST_DECADES);
        modifiers.add(CENTURY_HALF);
        modifiers.add(CENTURY_EXACT);
        modifiers.add(CENTURY_DOUBLE);
        modifiers.add(CENTURY_NOT_BEFORE);
        modifiers.add(NO_DATING);
        modifiers.add(ACCORDING_TO_SOURCE);
        modifiers.add(NOT_CLEAR);

        modifierYears.put(ACCORDING_TO_SOURCE, -1);
        modifierYears.put(CENTURY_DECADE, 10);
        modifierYears.put(CENTURY_DOUBLE, -1);
        modifierYears.put(CENTURY_DOUBLE_DECADE, 20);
        modifierYears.put(CENTURY_END, 5);
        modifierYears.put(CENTURY_EXACT, 100);
        modifierYears.put(CENTURY_FIRST_DECADES, 30);
        modifierYears.put(CENTURY_HALF, 50);
        modifierYears.put(CENTURY_LAST_DECADES, 30);
        modifierYears.put(CENTURY_MIDDLE, 1);
        modifierYears.put(CENTURY_NOT_BEFORE, -1);
        modifierYears.put(CENTURY_QUARTER, 25);
        modifierYears.put(CENTURY_START, 5);
        modifierYears.put(NO_DATING, -1);
        modifierYears.put(NOT_CLEAR, -1);
        modifierYears.put(YEAR_AND_FOLLOWING, 5);
        modifierYears.put(YEAR_CIRCA, 1);
        modifierYears.put(YEAR_EXACT, 1);
        modifierYears.put(YEAR_SINCE, -1);
    }

    /**
     * Available modifiers for datings.
     */
    public enum Modifier {
        ACCORDING_TO_SOURCE, CENTURY_DECADE, CENTURY_DOUBLE, CENTURY_DOUBLE_DECADE, CENTURY_END, CENTURY_EXACT,
        CENTURY_FIRST_DECADES, CENTURY_HALF, CENTURY_LAST_DECADES, CENTURY_MIDDLE, CENTURY_NOT_BEFORE, CENTURY_QUARTER,
        CENTURY_START, NO_DATING, NOT_CLEAR, YEAR_AND_FOLLOWING, YEAR_CIRCA, YEAR_EXACT, YEAR_SINCE
    }

    /**
     * Modifiers applied to normal modifiers.
     */
    public enum PreModifier {
        AFTER, BEFORE1, BEFORE2
    }

    /**
     * Returns the order index of a modifier.
     *
     * @param modifier a modifier
     * @return An integer.
     */
    public static int getModifierIndex(Modifier modifier) {
        int index = modifiers.indexOf(modifier.name());

        if (index == -1) {
            throw new IllegalArgumentException();
        }

        return index;
    }

    /**
     * Returns the order index of a pre-modifier.
     *
     * @param preModifier a pre-modifier
     * @return An integer.
     */
    public static int getPreModifierIndex(PreModifier preModifier) {
        if (preModifier == null) return 1;

        switch (preModifier) {
            case AFTER:
                return 2;
            case BEFORE1:
            case BEFORE2:
                return 0;
            default:
                throw new IllegalArgumentException();
        }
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
