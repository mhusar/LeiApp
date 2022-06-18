package leiapp.entity.geography.wikidata;

/**
 * Class defining allowed classes for Wikidata entities.
 */
public abstract class WikidataClass {
    /**
     * A class for administrative divisions of Italy.
     */
    public static final String ADMINISTRATIVE_DIVISION_OF_ITALY = "ADMINISTRATIVE_DIVISION_OF_ITALY";

    /**
     * A class for communes of France.
     */
    public static final String COMMUNE_OF_FRANCE = "COMMUNE_OF_FRANCE";

    /**
     * A class for communes of Italy.
     */
    public static final String COMMUNE_OF_ITALY = "COMMUNE_OF_ITALY";

    /**
     * A class for administrative subdivision libero consorzio comunale.
     */
    public static final String LIBERO_CONSORZIO_COMUNALE = "LIBERO_CONSORZIO_COMUNALE";

    /**
     * A class for metropolitan cities of Italy.
     */
    public static final String METROPOLITAN_CITY_OF_ITALY = "METROPOLITAN_CITY_OF_ITALY";

    /**
     * A class for provinces of Italy.
     */
    public static final String PROVINCE_OF_ITALY = "PROVINCE_OF_ITALY";

    /**
     * A class for regions of France.
     */
    public static final String REGION_OF_FRANCE = "REGION_OF_FRANCE";

    /**
     * A class for regions of Italy.
     */
    public static final String REGION_OF_ITALY = "REGION_OF_ITALY";

    /**
     * A class for sovereign states.
     */
    public static final String SOVEREIGN_STATE = "SOVEREIGN_STATE";

    /**
     * A class for administrative subdivision Unione Territoriale Intercomunale.
     */
    public static final String UNIONE_TERRITORIALE_INTERCOMUNALE = "UNIONE_TERRITORIALE_INTERCOMUNALE";

    /**
     * Allowed classes for Wikidata entities.
     */
    public enum Class {
        ADMINISTRATIVE_DIVISION_OF_ITALY, COMMUNE_OF_FRANCE, COMMUNE_OF_ITALY, LIBERO_CONSORZIO_COMUNALE,
        METROPOLITAN_CITY_OF_ITALY, PROVINCE_OF_ITALY, REGION_OF_FRANCE, REGION_OF_ITALY, SOVEREIGN_STATE,
        UNIONE_TERRITORIALE_INTERCOMUNALE
    }
}
