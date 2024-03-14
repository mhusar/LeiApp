package leiapp.entity.atom;

/**
 * Class defining allowed types for atoms.
 */
public class AtomType {
    /**
     * A type for all atoms.
     */
    public static final String ALL = "ALL";

    /**
     * A type for the body part of an article.
     */
    public static final String BODY = "BODY";

    /**
     * A type for the commentary part of an article.
     */
    public static final String COMMENTARY = "COMMENTARY";

    /**
     * A type for the obsolete atoms of an article.
     */
    public static final String OBSOLETE = "OBSOLETE";

    /**
     * Allowed types for atoms.
     */
    public enum Type {
        ALL, BODY, COMMENTARY, OBSOLETE
    }
}
