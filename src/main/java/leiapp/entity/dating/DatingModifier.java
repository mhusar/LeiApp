package leiapp.entity.dating;

import java.util.ArrayList;
import java.util.List;

/**
 * A class representing modifiers of datings.
 */
public class DatingModifier {
    /**
     * A list representing the sequence of dating modifiers.
     */
    private final static List<String> modifiers = new ArrayList<>();

    /**
     * 1984
     */
    public static final String YEAR_EXACT = "YEAR_EXACT";

    /**
     * 1984 ca.
     */
    public static final String YEAR_CIRCA = "YEAR_CIRCA";

    /**
     * sec. XX
     */
    public static final String CENTURY_EXACT = "CENTURY_EXACT";

    /**
     * sec. XX ca.
     */
    public static final String CENTURY_CIRCA = "CENTURY_CIRCA";

    static {
        modifiers.add(YEAR_EXACT);
        modifiers.add(YEAR_CIRCA);
        modifiers.add(CENTURY_EXACT);
        modifiers.add(CENTURY_CIRCA);
    }

    /**
     * Available modifiers for datings.
     */
    public enum Modifier {
        YEAR_EXACT, YEAR_CIRCA,
        CENTURY_EXACT, CENTURY_CIRCA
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
}
