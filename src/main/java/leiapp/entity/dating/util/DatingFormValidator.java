package leiapp.entity.dating.util;

import leiapp.entity.dating.BaseDatingEditPanel;
import leiapp.entity.dating.Dating;
import leiapp.entity.dating.DatingModifier;
import org.apache.wicket.markup.html.form.Form;
import org.apache.wicket.markup.html.form.NumberTextField;
import org.apache.wicket.model.StringResourceModel;

import java.util.Map;

/**
 * A validator for components of class BaseDatingEditPanel.
 */
public class DatingFormValidator {
    private static final Map<DatingModifier.Modifier, Integer> numberOfParams = Map
            .ofEntries(Map.entry(DatingModifier.Modifier.ACCORDING_TO_SOURCE, 0),
                    Map.entry(DatingModifier.Modifier.NO_DATING, 0),
                    Map.entry(DatingModifier.Modifier.NOT_CLEAR, 0),
                    Map.entry(DatingModifier.Modifier.CENTURY_END, 1),
                    Map.entry(DatingModifier.Modifier.CENTURY_EXACT, 1),
                    Map.entry(DatingModifier.Modifier.CENTURY_FIRST_DECADES, 1),
                    Map.entry(DatingModifier.Modifier.CENTURY_LAST_DECADES, 1),
                    Map.entry(DatingModifier.Modifier.CENTURY_MIDDLE, 1),
                    Map.entry(DatingModifier.Modifier.CENTURY_NOT_BEFORE, 1),
                    Map.entry(DatingModifier.Modifier.CENTURY_START, 1),
                    Map.entry(DatingModifier.Modifier.YEAR_AND_FOLLOWING, 1),
                    Map.entry(DatingModifier.Modifier.YEAR_CIRCA, 1),
                    Map.entry(DatingModifier.Modifier.YEAR_EXACT, 1),
                    Map.entry(DatingModifier.Modifier.YEAR_SINCE, 1),
                    Map.entry(DatingModifier.Modifier.CENTURY_DECADE, 2),
                    Map.entry(DatingModifier.Modifier.CENTURY_DOUBLE, 2),
                    Map.entry(DatingModifier.Modifier.CENTURY_DOUBLE_DECADE, 2),
                    Map.entry(DatingModifier.Modifier.CENTURY_HALF, 2),
                    Map.entry(DatingModifier.Modifier.CENTURY_QUARTER, 2));

    /**
     * Checks if the number of parameters is valid.
     *
     * @param form               a form
     * @param singleDatingNumber the single dating which is validated
     * @param numberOfParams allowed number of params
     * @param param1             a parameter value
     * @param param2             a parameter value
     */
    private static void checkNumberOfParameters(Form<Dating> form, int singleDatingNumber, int numberOfParams,
                                                   Integer param1, Integer param2) {
        if (numberOfParams == 0) {
            if (param1 != null || param2 != null) {
                form.error(new StringResourceModel("DatingFormValidator.noParamsNeeded")
                        .setParameters(singleDatingNumber).getString());
            }
        } else if (numberOfParams == 1) {
            if (param1 == null) {
                form.error(new StringResourceModel("DatingFormValidator.param1IsMissing")
                        .setParameters(singleDatingNumber).getString());
            } else if (param2 != null) {
                form.error(new StringResourceModel("DatingFormValidator.param2IsNotNeeded")
                        .setParameters(singleDatingNumber).getString());
            }
        } else if (numberOfParams == 2) {
            if (param1 == null) {
                form.error(new StringResourceModel("DatingFormValidator.param1IsMissing")
                        .setParameters(singleDatingNumber).getString());
            } else if (param2 == null) {
                form.error(new StringResourceModel("DatingFormValidator.param2IsMissing")
                        .setParameters(singleDatingNumber).getString());
            }
        }
    }

    /**
     * Validates form components belonging to a single dating.
     *
     * @param form               a form
     * @param singleDatingNumber the single dating which is validated
     * @param preModifierChoice  a drop-down choice for pre-modifiers
     * @param modifierChoice     a drop-down choice for modifiers
     * @param param1TextField    a text-field for parameter 1
     * @param param2TextField    a text-field for parameter 2
     */
    public static void validateSingleDating(Form<Dating> form, int singleDatingNumber,
                                            BaseDatingEditPanel.DatingPreModifierDropDownChoice preModifierChoice,
                                            BaseDatingEditPanel.DatingModifierDropDownChoice modifierChoice,
                                            NumberTextField<Integer> param1TextField,
                                            NumberTextField<Integer> param2TextField) {
        DatingModifier.PreModifier preModifier = preModifierChoice.getConvertedInput();
        DatingModifier.Modifier modifier = modifierChoice.getConvertedInput();
        Integer param1 = param1TextField.getConvertedInput();
        Integer param2 = param2TextField.getConvertedInput();

        validateSingleDating(form, singleDatingNumber, preModifier, modifier, param1, param2);
    }

    /**
     * Validates values of form components belonging to a single dating.
     *
     * @param form               a form
     * @param singleDatingNumber the single dating which is validated
     * @param preModifier        a pre-modifier value
     * @param modifier           a modifier value
     * @param param1             a parameter value
     * @param param2             a parameter value
     */
    public static void validateSingleDating(Form<Dating> form, int singleDatingNumber,
                                            DatingModifier.PreModifier preModifier, DatingModifier.Modifier modifier,
                                            Integer param1, Integer param2) {
        if (preModifier == null && modifier == null && param1 == null && param2 == null) {
            return;
        }

        if (modifier != null) {
            if (numberOfParams.get(modifier) != null) {
                checkNumberOfParameters(form, singleDatingNumber, numberOfParams.get(modifier), param1, param2);
            } else {
                form.error(new StringResourceModel("DatingFormValidator.modifierIsUnknown")
                        .setParameters(singleDatingNumber).getString());
            }
        } else {
            form.error(new StringResourceModel("DatingFormValidator.modifierIsMissing")
                    .setParameters(singleDatingNumber).getString());
        }
    }
}
