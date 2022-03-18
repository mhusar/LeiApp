package leiapp.util;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;

/**
 * A string builder for objects.
 */
public class ToStringBuilder {
    /**
     * An object mapper.
     */
    private static final ObjectMapper mapper = new ObjectMapper().enable(SerializationFeature.INDENT_OUTPUT);

    /**
     * Returns a string representation of an object.
     *
     * @param object an object
     * @param id an id
     * @return A string.
     */
    public static String build(Object object, Integer id) {
        try {
            return String.format("%s#%d %s", object.getClass().getSimpleName(), id, mapper.writeValueAsString(object));
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }

        return String.format("%s#%d", object.getClass().getSimpleName(), id);
    }
}
