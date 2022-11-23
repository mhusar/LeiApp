package leiapp.entity.dating.util;

import leiapp.entity.dating.DatingModifier;
import leiapp.entity.dating.Dating;
import leiapp.entity.dating.SingleDating;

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
        int startYear = StartYearComputer.fromSingleDating(dating.getStart1());
        SingleDating start1 = dating.getStart1();
        SingleDating start2 = dating.getStart2();
        SingleDating end1 = dating.getEnd1();
        SingleDating end2 = dating.getEnd2();
        int start1StartYear = StartYearComputer.fromSingleDating(start1);
        int start1PreModifierIndex = DatingModifier.getPreModifierIndex(start1.getPreModifier());
        int start1ModifierIndex = DatingModifier.getModifierIndex(start1.getModifier());

        orderStringBuilder.append(String.format("%04d", start1StartYear));
        orderStringBuilder.append(String.format("%01d", start1PreModifierIndex));
        orderStringBuilder.append(String.format("%02d", start1ModifierIndex));

        if (dating.getStart2() != null) {
            int start2StartYear = StartYearComputer.fromSingleDating(start2);
            int start2PreModifierIndex = DatingModifier.getPreModifierIndex(start2.getPreModifier());
            int start2ModifierIndex = DatingModifier.getModifierIndex(start2.getModifier());

            orderStringBuilder.append(String.format("%04d", start2StartYear));
            orderStringBuilder.append(String.format("%01d", start2PreModifierIndex));
            orderStringBuilder.append(String.format("%02d", start2ModifierIndex));
        } else {
            orderStringBuilder.append(String.format("%04d", 0));
            orderStringBuilder.append(String.format("%01d", 0));
            orderStringBuilder.append(String.format("%02d", 0));
        }

        if (dating.getEnd1() != null) {
            int end1EndYear = EndYearComputer.fromSingleDating(end1);
            int end1PreModifierIndex = DatingModifier.getPreModifierIndex(end1.getPreModifier());
            int end1ModifierIndex = DatingModifier.getModifierIndex(end1.getModifier());

            orderStringBuilder.append(String.format("%04d", end1EndYear));
            orderStringBuilder.append(String.format("%01d", end1PreModifierIndex));
            orderStringBuilder.append(String.format("%02d", end1ModifierIndex));

            if (dating.getEnd2() != null) {
                int end2EndYear = EndYearComputer.fromSingleDating(end2);
                int end2PreModifierIndex = DatingModifier.getPreModifierIndex(end2.getPreModifier());
                int end2ModifierIndex = DatingModifier.getModifierIndex(end2.getModifier());

                orderStringBuilder.append(String.format("%04d", end2EndYear));
                orderStringBuilder.append(String.format("%01d", end2PreModifierIndex));
                orderStringBuilder.append(String.format("%02d", end2ModifierIndex));
            } else {
                orderStringBuilder.append(String.format("%04d", 0));
                orderStringBuilder.append(String.format("%01d", 0));
                orderStringBuilder.append(String.format("%02d", 0));
            }
        } else {
            int start1EndYear = EndYearComputer.fromSingleDating(start1);

            orderStringBuilder.append(String.format("%04d", start1EndYear));
            orderStringBuilder.append(String.format("%01d", start1PreModifierIndex));
            orderStringBuilder.append(String.format("%02d", start1ModifierIndex));

            if (dating.getStart2() != null) {
                int start2EndYear = EndYearComputer.fromSingleDating(start2);
                int start2PreModifierIndex = DatingModifier.getPreModifierIndex(start2.getPreModifier());
                int start2ModifierIndex = DatingModifier.getModifierIndex(start2.getModifier());

                orderStringBuilder.append(String.format("%04d", start2EndYear));
                orderStringBuilder.append(String.format("%01d", start2PreModifierIndex));
                orderStringBuilder.append(String.format("%02d", start2ModifierIndex));
            } else {
                orderStringBuilder.append(String.format("%04d", 0));
                orderStringBuilder.append(String.format("%01d", 0));
                orderStringBuilder.append(String.format("%02d", 0));
            }
        }

        orderStringBuilder.append(String.format("%01d", (dating.getIsUncertain()) ? 1 : 0));
        dating.setStartYear(startYear);
        dating.setOrderString(orderStringBuilder.toString());
    }
}