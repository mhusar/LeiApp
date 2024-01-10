package leiapp.entity.atom;

import org.apache.wicket.extensions.ajax.markup.html.autocomplete.DefaultCssAutoCompleteTextField;
import org.apache.wicket.markup.head.CssHeaderItem;
import org.apache.wicket.markup.head.IHeaderResponse;
import org.apache.wicket.markup.html.form.Form;
import org.apache.wicket.markup.html.form.TextArea;
import org.apache.wicket.request.resource.CssResourceReference;

/**
 * A auto-complete text area for atom definitions.
 */
public class AtomDefinitionAutoCompleteTextArea extends TextArea<String> {
    /**
     * Creates a auto-complete text area for atom definitions.
     *
     * @param form a form
     */
    public AtomDefinitionAutoCompleteTextArea(Form<?> form) {
        super("definition");
        add(new AtomDefinitionAutoCompleteBehavior(form));
        setOutputMarkupId(true);
    }

    /**
     * Renders a reference to default CSS stylesheets in the head.
     *
     * @param response a response
     */
    @Override
    public void renderHead(final IHeaderResponse response) {
        super.renderHead(response);

        response.render(CssHeaderItem.forReference(
                new CssResourceReference(DefaultCssAutoCompleteTextField.class,
                        "DefaultCssAutoCompleteTextField.css")));
    }
}
