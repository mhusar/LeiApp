package leiapp.entity.dating.util;

import com.sun.istack.Nullable;
import leiapp.entity.dating.Dating;
import leiapp.entity.dating.DatingModifier;

import static leiapp.entity.dating.DatingModifier.Modifier.*;

/**
 * A builder class for datings.
 */
public class DatingBuilder {
    /**
     * Creates a dating from a modifier and a number.
     *
     * @param startModifier a start modifier
     * @param startNumber   a start number
     * @return A Dating object.
     */
    public static Dating createDating(DatingModifier.Modifier startModifier, Integer startNumber)
            throws IllegalArgumentException {
        if (startModifier == CENTURY_DECADE || startModifier == CENTURY_DOUBLE_DECADE || startModifier == CENTURY_HALF
                || startModifier == CENTURY_QUARTER) {
            throw new IllegalArgumentException();
        }

        Dating dating = new Dating();
        DateRangeBuilder.DateRange dateRange = DateRangeBuilder.createDateRange(startModifier, startNumber);
        Integer startBaseOrder = DatingBaseOrderBuilder.createNumber(startModifier, startNumber);
        Integer startModifierOrder = DatingModifier.getModifierIndex(startModifier);

        dating.setStartBaseOrder(startBaseOrder);
        dating.setStartModifier(startModifier);
        dating.setStartModifierOrder(startModifierOrder);
        dating.setStartNumber(startNumber);
        dating.setStartDate(dateRange.startDate);
        dating.setEndDate(dateRange.endDate);

        return dating;
    }

    /**
     * Creates a dating from a modifier, an ordinal number and a number.
     *
     * @param startModifier      a start modifier
     * @param startOrdinalNumber an ordinal number
     * @param startNumber        a start number
     * @return A Dating object.
     */
    public static Dating createDating(DatingModifier.Modifier startModifier, Integer startOrdinalNumber,
                                      Integer startNumber) throws IllegalArgumentException {
        Dating dating = new Dating();
        DateRangeBuilder.DateRange dateRange = DateRangeBuilder.createDateRange(startModifier, startOrdinalNumber,
                startNumber);
        Integer startBaseOrder = DatingBaseOrderBuilder.createNumber(startModifier, startOrdinalNumber,
                startNumber);
        Integer startModifierOrder = DatingModifier.getModifierIndex(startModifier);

        dating.setStartBaseOrder(startBaseOrder);
        dating.setStartModifier(startModifier);
        dating.setStartModifierOrder(startModifierOrder);
        dating.setStartNumber(startNumber);
        dating.setStartOrdinalNumber(startOrdinalNumber);
        dating.setStartDate(dateRange.startDate);
        dating.setEndDate(dateRange.endDate);

        return dating;
    }

    /**
     * Creates a from/to dating from modifiers, (ordinal numbers) and numbers.
     *
     * @param startModifier      start modifier
     * @param startOrdinalNumber an ordinal number (nullable)
     * @param startNumber        start number
     * @param endModifier        start modifier
     * @param endOrdinalNumber   an ordinal number (nullable)
     * @param endNumber          start number
     * @return A Dating object.
     */
    public static Dating createDating(DatingModifier.Modifier startModifier, @Nullable Integer startOrdinalNumber,
                                      Integer startNumber, DatingModifier.Modifier endModifier,
                                      @Nullable Integer endOrdinalNumber, Integer endNumber)
            throws IllegalArgumentException {
        Dating dating = new Dating();
        DateRangeBuilder.DateRange dateRange = DateRangeBuilder.createDateRange(startModifier, startOrdinalNumber,
                startNumber, endModifier, endOrdinalNumber, endNumber);
        Integer startModifierOrder = DatingModifier.getModifierIndex(startModifier);
        Integer endModifierOrder = DatingModifier.getModifierIndex(startModifier);
        Integer startBaseOrder, endBaseOrder;

        if (startOrdinalNumber != null) {
            startBaseOrder = DatingBaseOrderBuilder.createNumber(startModifier, startOrdinalNumber, startNumber);
        } else {
            startBaseOrder = DatingBaseOrderBuilder.createNumber(startModifier, startNumber);
        }

        if (endOrdinalNumber != null) {
            endBaseOrder = DatingBaseOrderBuilder.createNumber(endModifier, endOrdinalNumber, endNumber);
        } else {
            endBaseOrder = DatingBaseOrderBuilder.createNumber(endModifier, endNumber);
        }

        dating.setStartBaseOrder(startBaseOrder);
        dating.setStartModifier(startModifier);
        dating.setStartModifierOrder(startModifierOrder);
        dating.setStartNumber(startNumber);
        dating.setStartOrdinalNumber(startOrdinalNumber);
        dating.setStartDate(dateRange.startDate);

        dating.setEndBaseOrder(endBaseOrder);
        dating.setEndModifier(endModifier);
        dating.setEndModifierOrder(endModifierOrder);
        dating.setEndNumber(endNumber);
        dating.setEndOrdinalNumber(endOrdinalNumber);
        dating.setEndDate(dateRange.endDate);

        return dating;
    }
}
