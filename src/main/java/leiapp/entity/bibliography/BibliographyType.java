package leiapp.entity.bibliography;

/**
 * Class defining allowed types for BiG data.
 */
public class BibliographyType {
    /**
     * A type for Artesia.
     */
    public static final String ARTESIA = "ARTESIA";

    /**
     * A type for ATLiSOr.
     */
    public static final String ATLISOR = "ATLISOR";

    /**
     * A type for Battaglia.
     */
    public static final String BATTAGLIA = "BATTAGLIA";

    /**
     * A type for cards.
     */
    public static final String CARD = "CARD";

    /**
     * A type for ChVa.
     */
    public static final String CHVA = "CHVA";

    /**
     * A type for Datini.
     */
    public static final String DATINI = "DATINI";

    /**
     * A type for DiVo.
     */
    public static final String DIVO = "DIVO";

    /**
     * A type for ItalArt.
     */
    public static final String ITALART = "ITALART";

    /**
     * Needed if no type is selected.
     */
    public static final String NONE = "NONE";

    /**
     * Another type for Battaglia.
     */
    public static final String PRE_BATTAGLIA = "PRE_BATTAGLIA";

    /**
     * A type for ReMediA.
     */
    public static final String REMEDIA = "REMEDIA";

    /**
     * A type for OVI.
     */
    public static final String OVI = "OVI";

    /**
     * A type for VEV.
     */
    public static final String VEV = "VEV";

    /**
     * Allowed types for Big data.
     */
    public enum Type {
        BATTAGLIA, OVI, CARD, ARTESIA, ATLISOR, CHVA, DATINI, DIVO, ITALART, PRE_BATTAGLIA, REMEDIA, VEV, NONE
    }
}
