package leiapp.ui.xmleditor;

import org.apache.wicket.markup.html.form.Form;
import org.apache.wicket.markup.html.form.FormComponent;
import org.apache.wicket.markup.html.form.validation.AbstractFormValidator;

import java.util.regex.Pattern;

/**
 * A validator for XML editors.
 */
public class XmlTemplateValidator extends AbstractFormValidator {
    /**
     * Form components.
     */
    private final FormComponent<?>[] components;

    /**
     * Creates an XML editor validator
     *
     * @param xmlEditor an XML editor
     */
    public XmlTemplateValidator(XmlEditor xmlEditor) {
        components = new FormComponent<?>[]{xmlEditor};
    }

    /**
     * Returns an array of dependent form components.
     *
     * @return Form components.
     */
    @Override
    public FormComponent<?>[] getDependentFormComponents() {
        return components;
    }

    /**
     * Validates the form.
     *
     * @param form a form
     */
    @Override
    public void validate(Form<?> form) {
        XmlEditor xmlEditor = (XmlEditor) components[0];
        String convertedInput = xmlEditor.getConvertedInput();

        if (convertedInput != null) {
            if (convertedInput.contains("%s")) {
                String[] templateLines = convertedInput.split("\\r?\\n");

                if (Pattern.compile("%s").matcher(convertedInput).results().count() > 1) {
                    form.error(form.getString("XmlTemplateValidator.placeholder-found-multiple-times"));
                    return;
                }

                for (String templateLine : templateLines) {
                    if (templateLine.equals("%s")) {
                        return;
                    }
                }

                form.error(form.getString("XmlTemplateValidator.placeholder-not-found"));
            } else {
                form.error(form.getString("XmlTemplateValidator.placeholder-not-found"));
            }
        }
    }
}
