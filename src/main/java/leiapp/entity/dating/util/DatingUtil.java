package leiapp.entity.dating.util;

import leiapp.entity.dating.DatingModifier;
import leiapp.entity.dating.Dating;

import static leiapp.entity.dating.DatingModifier.Modifier.ACCORDING_TO_SOURCE;
import static leiapp.entity.dating.DatingModifier.Modifier.NOT_CLEAR;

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
        DatingModifier.PreModifier startPreModifier = dating.getStart1().getPreModifier(), endPreModifier;
        int startYear = StartYearComputer.fromSingleDating(dating.getStart1()), endYear;
        int startYearFromSlash = (dating.getStart2() != null) ? 1 : 0;
        int endYearFromSlash = (dating.getEnd2() != null) ? 1 : 0;
        int uncertain = (dating.getIsUncertain()) ? 1 : 0;

        if (dating.getEnd2() != null) {
            endModifier = dating.getEnd2().getModifier();
            endPreModifier = dating.getEnd2().getPreModifier();
            endYear = EndYearComputer.fromSingleDating(dating.getEnd2());
        } else {
            if (dating.getEnd1() != null) {
                endModifier = dating.getEnd1().getModifier();
                endPreModifier = dating.getEnd1().getPreModifier();
                endYear = EndYearComputer.fromSingleDating(dating.getEnd1());
            } else {
                if (dating.getStart2() != null) {
                    endModifier = dating.getStart2().getModifier();
                    endPreModifier = dating.getStart2().getPreModifier();
                    endYear = EndYearComputer.fromSingleDating(dating.getStart2());
                } else {
                    endModifier = dating.getStart1().getModifier();
                    endPreModifier = dating.getStart1().getPreModifier();
                    endYear = EndYearComputer.fromSingleDating(dating.getStart1());
                }
            }
        }

        orderStringBuilder.append(String.format("%04d", startYear));
        orderStringBuilder.append(String.format("%01d", DatingModifier.getPreModifierIndex(startPreModifier)));
        orderStringBuilder.append(String.format("%04d", endYear));
        orderStringBuilder.append(String.format("%01d", DatingModifier.getPreModifierIndex(endPreModifier)));
        orderStringBuilder.append(String.format("%02d", DatingModifier.getModifierIndex(startModifier)));
        orderStringBuilder.append(String.format("%02d", DatingModifier.getModifierIndex(endModifier)));
        orderStringBuilder.append(String.format("%01d", startYearFromSlash));
        orderStringBuilder.append(String.format("%01d", endYearFromSlash));
        orderStringBuilder.append(String.format("%01d", uncertain));

        dating.setStartYear(startYear);
        dating.setOrderString(orderStringBuilder.toString());
    }
}