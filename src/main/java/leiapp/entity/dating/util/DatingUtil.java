package leiapp.entity.dating.util;

import leiapp.entity.dating.DatingModifier;
import leiapp.entity.dating.Dating;

/**
 * A helper class for datings.
 */
public class DatingUtil {
    /**
     * Computes and applies a dating string.
     *
     * @param dating a dating
     */
    public static void applyDatingString(Dating dating) {
        dating.setDatingString(DatingStringBuilder.fromDating(dating));
    }

    /**
     * Computes and applies an order string.
     *
     * @param dating a dating
     */
    public static void applyOrderString(Dating dating) {
        StringBuilder orderStringBuilder = new StringBuilder();
        DatingModifier.Modifier startModifier = dating.getStart1().getModifier(), endModifier;
        int startYear = StartYearComputer.fromSingleDating(dating.getStart1()), endYear;

        if (dating.getEnd2() != null) {
            endModifier = dating.getEnd2().getModifier();
            endYear = EndYearComputer.fromSingleDating(dating.getEnd2());
        } else {
            if (dating.getEnd1() != null) {
                endModifier = dating.getEnd1().getModifier();
                endYear = EndYearComputer.fromSingleDating(dating.getEnd1());
            } else {
                if (dating.getStart2() != null) {
                    endModifier = dating.getStart2().getModifier();
                    endYear = EndYearComputer.fromSingleDating(dating.getStart2());
                } else {
                    endModifier = dating.getStart1().getModifier();
                    endYear = EndYearComputer.fromSingleDating(dating.getStart1());
                }
            }
        }

        orderStringBuilder.append(String.format("%04d", startYear));
        orderStringBuilder.append(String.format("%04d", endYear));
        orderStringBuilder.append(String.format("%02d", DatingModifier.getModifierIndex(startModifier)));
        orderStringBuilder.append(String.format("%02d", DatingModifier.getModifierIndex(endModifier)));

        dating.setStartYear(startYear);
        dating.setOrderString(orderStringBuilder.toString());
    }


}