package leiapp.entity.dating.util;

import leiapp.entity.dating.Dating;
import leiapp.entity.dating.DatingModifier;
import leiapp.entity.dating.SingleDating;

import java.util.List;

/**
 * A helper class for datings.
 */
public class DatingUtil {
    /**
     * Computes and sets a dating string.
     *
     * @param dating a dating
     */
    public static void setDatingString(Dating dating) {
        dating.setDatingString(DatingStringBuilder.fromDating(dating));
    }

    /**
     * Computes and sets an order string.
     *
     * @param dating a dating
     */
    public void setOrderString(Dating dating) {
        List<SingleDating> fromDatings = dating.getFromDatings();
        List<SingleDating> toDatings = dating.getToDatings();
        StringBuilder orderStringBuilder = new StringBuilder();
        SingleDating firstSingleDating = fromDatings.get(0);
        DatingModifier.Modifier firstModifier = firstSingleDating.getModifier();
        int firstStartYear = StartYearComputer.fromSingleDating(firstSingleDating);

        orderStringBuilder.append(String.format("%04d", firstStartYear));
        orderStringBuilder.append("#");
        orderStringBuilder.append(String.format("%02d", DatingModifier.getModifierIndex(firstModifier)));

        if (toDatings.size() > 0) {
            SingleDating lastSingleDating = toDatings.get(toDatings.size() - 1);
            DatingModifier.Modifier lastModifier = lastSingleDating.getModifier();
            int lastStartYear = StartYearComputer.fromSingleDating(lastSingleDating);
            int numberOfYears = lastStartYear + DatingModifier.getModifierYears(lastModifier);
            int lastEndYear = lastStartYear + numberOfYears - 1;

            orderStringBuilder.append("#");
            orderStringBuilder.append(String.format("%04d", lastEndYear));
            orderStringBuilder.append("#");
            orderStringBuilder.append(String.format("%02d", DatingModifier.getModifierIndex(lastModifier)));
        }

        dating.setOrderString(orderStringBuilder.toString());
    }
}
