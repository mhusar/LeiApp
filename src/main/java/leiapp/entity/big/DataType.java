package leiapp.entity.big;

/**
 * Class defining allowed types for BiG data.
 */
public class DataType {
    /**
     * A type for Battaglia.
     */
    public static final String BATTAGLIA = "BATTAGLIA";

    /**
     * A type for cards.
     */
    public static final String CARD = "CARD";

    /**
     * Another type for Battaglia.
     */
    public static final String PRE_BATTAGLIA = "PRE_BATTAGLIA";

    /**
     * A type for OVI.
     */
    public static final String OVI = "OVI";

    /**
     * Allowed types for Big data.
     */
    public enum Type {
        BATTAGLIA, CARD, PRE_BATTAGLIA, OVI
    }
}
