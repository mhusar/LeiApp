package leiapp.util;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.hibernate5.Hibernate5Module;

/**
 * A string builder for objects.
 */
public class ToStringBuilder {
    /**
     * An object mapper.
     */
    private static final ObjectMapper mapper = new ObjectMapper();

    /**
     * Returns a string representation of an object.
     *
     * @param object an object
     * @param id an id
     * @return A string.
     */
    public static String build(Object object, Integer id) {
        mapper.registerModule(new Hibernate5Module());

        try {
            String jsonString = mapper.writeValueAsString(object);
            return String.format("%s#%d %s", object.getClass().getSimpleName(), id, jsonString);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }

        return String.format("%s#%d", object.getClass().getSimpleName(), id);
    }
}
