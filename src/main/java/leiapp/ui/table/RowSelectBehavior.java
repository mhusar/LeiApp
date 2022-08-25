package leiapp.ui.table;

import org.apache.wicket.Component;
import org.apache.wicket.behavior.Behavior;
import org.apache.wicket.markup.head.IHeaderResponse;
import org.apache.wicket.markup.head.JavaScriptHeaderItem;
import org.apache.wicket.request.resource.JavaScriptResourceReference;
import org.apache.wicket.request.resource.PackageResourceReference;

/**
 * A behavior enabling ctrl/shift row selection.
 */
public class RowSelectBehavior extends Behavior {
    /**
     * Renders to the web response what the component wants to contribute.
     *
     * @param component component object
     * @param response  response object
     */
    @Override
    public void renderHead(Component component, IHeaderResponse response) {
        PackageResourceReference javaScriptReference = new JavaScriptResourceReference(GenericDataTable.class,
                "scripts/row-select.js");
        response.render(JavaScriptHeaderItem.forReference(javaScriptReference));
    }
}
