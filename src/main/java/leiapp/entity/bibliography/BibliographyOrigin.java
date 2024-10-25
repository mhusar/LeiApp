package leiapp.entity.bibliography;

/**
 * Class defining allowed origins for BiG data.
 */
public class BibliographyOrigin {
    /**
     * An origin for Artesia.
     */
    public static final String ARTESIA = "ARTESIA";

    /**
     * An origin for ATLiSOr.
     */
    public static final String ATLISOR = "ATLISOR";

    /**
     * An origin for Battaglia.
     */
    public static final String BATTAGLIA = "BATTAGLIA";

    /**
     * An origin for BIZ.
     */
    public static final String BIZ = "BIZ";

    /**
     * An origin for cards.
     */
    public static final String CARD = "CARD";

    /**
     * An origin for ChVa.
     */
    public static final String CHVA = "CHVA";

    /**
     * An origin for Datini.
     */
    public static final String DATINI = "DATINI";

    /**
     * An origin for DiVo.
     */
    public static final String DIVO = "DIVO";

    /**
     * An origin for ItalArt.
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
     * An origin for ReMediA.
     */
    public static final String REMEDIA = "REMEDIA";

    /**
     * An origin for OVI.
     */
    public static final String OVI = "OVI";

    /**
     * An origin for VEV.
     */
    public static final String VEV = "VEV";

    /**
     * Allowed origins for Big data.
     */
    public enum Origin {
        BATTAGLIA, BIZ, ARTESIA, ATLISOR, CARD, CHVA, DATINI, DIVO, ITALART, NONE, OVI, PRE_BATTAGLIA, REMEDIA, VEV
    }
}
