package leiapp.ui.panel;

import org.apache.wicket.ajax.AjaxRequestTarget;
import org.apache.wicket.ajax.markup.html.AjaxFallbackLink;
import org.apache.wicket.authorization.Action;
import org.apache.wicket.authroles.authorization.strategies.role.annotations.AuthorizeAction;
import org.apache.wicket.authroles.authorization.strategies.role.annotations.AuthorizeInstantiation;
import org.apache.wicket.extensions.ajax.markup.html.tabs.AjaxTabbedPanel;
import org.apache.wicket.extensions.markup.html.tabs.ITab;
import org.apache.wicket.markup.ComponentTag;
import org.apache.wicket.markup.html.WebMarkupContainer;

import java.util.List;
import java.util.Optional;

/**
 * A tabbed panel able to switch between multiple tabs.
 *
 * @param <T> entity type
 */
@AuthorizeInstantiation({"SIGNED_IN"})
public class TabbedPanel<T extends ITab> extends AjaxTabbedPanel<T> {
    public TabbedPanel(String id, List<T> tabs) {
        super(id, tabs);
    }

    /**
     * Returns the CSS class of a selected tab.
     *
     * @return A string.
     */
    @Override
    protected String getSelectedTabCssClass() {
        return "";
    }

    /**
     * Returns the CSS class for a tab container.
     *
     * @return A string.
     */
    @Override
    protected String getTabContainerCssClass() {
        return "tabs-container";
    }

    /**
     * Creates a new link.
     *
     * @param linkId ID of the link
     * @param index  index of the link
     * @return A link.
     */
    @Override
    protected WebMarkupContainer newLink(String linkId, int index) {
        return new AjaxFallbackLink<Void>(linkId) {
            private static final long serialVersionUID = 1L;

            @Override
            protected void onComponentTag(ComponentTag tag) {
                super.onComponentTag(tag);

                if (index == getSelectedTab()) {
                    tag.put("class", "nav-link active");
                }
            }

            @Override
            public void onClick(Optional<AjaxRequestTarget> targetOptional) {
                setSelectedTab(index);
                targetOptional.ifPresent(target -> {
                    target.add(TabbedPanel.this);
                    target.appendJavaScript("jQuery(window).trigger('resize');");
                });
                onAjaxUpdate(targetOptional);
            }
        };
    }
}