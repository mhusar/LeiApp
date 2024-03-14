package leiapp.entity.bibliography;

/**
 * Class defining categories of cards.
 */
public class CardCategory {
    /**
     * A category for ad hoc siglums.
     */
    public static final String AD_HOC = "AD_HOC";

    /**
     * A category for body siglums.
     */
    public static final String BODY = "BODY";

    /**
     * A category for commentary siglums.
     */
    public static final String COMMENTARY = "COMMENTARY";

    /**
     * Allowed categories for cards.
     */
    public enum Category {
        AD_HOC, BODY, COMMENTARY
    }
}
