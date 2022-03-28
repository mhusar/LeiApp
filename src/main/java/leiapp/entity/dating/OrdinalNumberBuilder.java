package leiapp.entity.dating;

/**
 * A builder class for ordinal numbers (“data ordinatrice”).
 */
public class OrdinalNumberBuilder {
    /**
     * Creates ordinal numbers from a modifier and a number.
     *
     * @param modifier a modifier
     * @param number a number for a year or a century
     * @return An ordinal number.
     */
    public static Integer createOrdinalNumber(DatingModifier.Modifier modifier, Integer number) {
        switch(modifier) {
            case CENTURY_AFTER:
                return (number * 100) + 1;
            case CENTURY_BEFORE:
                return ((number - 1) * 100);
            case CENTURY_CIRCA:
            case CENTURY_EXACT:
                return ((number - 1) * 100) + 1;
            case YEAR_AFTER:
                return number + 1;
            case YEAR_BEFORE:
                return number - 1;
            case YEAR_CIRCA:
            case YEAR_EXACT:
                return number;
            default:
                throw new IllegalArgumentException();
        }
    }
}
