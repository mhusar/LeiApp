package leiapp.entity.article;

import leiapp.ui.panel.ModalMessagePanel;
import leiapp.ui.table.GenericDataTable;
import org.apache.wicket.ajax.AjaxRequestTarget;
import org.apache.wicket.authorization.Action;
import org.apache.wicket.authroles.authorization.strategies.role.annotations.AuthorizeAction;
import org.apache.wicket.markup.html.WebMarkupContainer;
import org.apache.wicket.model.StringResourceModel;

/**
 * A panel containing a modal window dialog asking if an article shall be deleted.
 */
@AuthorizeAction(action = Action.RENDER, roles = {"SIGNED_IN"})
public class ArticlePlaceholderDeleteConfirmPanel extends ModalMessagePanel {
    /**
     * A data table.
     */
    private final GenericDataTable<ArticlePlaceholder> dataTable;

    /**
     * A container with data table controls.
     */
    private final WebMarkupContainer container;

    /**
     * Creates a panel.
     *
     * @param dataTable data table that is refreshed
     * @param container a container with data table controls.
     */
    public ArticlePlaceholderDeleteConfirmPanel(GenericDataTable<ArticlePlaceholder> dataTable, WebMarkupContainer container) {
        super("articlePlaceholderDeleteConfirmPanel", DialogType.YES_NO);
        this.dataTable = dataTable;
        this.container = container;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String getTitleString() {
        return getString("ArticlePlaceholderDeleteConfirmPanel.title");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public StringResourceModel getMessageModel() {
        ArticlePlaceholder articlePlaceholder = (ArticlePlaceholder) getDefaultModelObject();

        return new StringResourceModel("ArticlePlaceholderDeleteConfirmPanel.message", this, getDefaultModel())
                .setParameters(String.format("<b>%s</b>", articlePlaceholder.getIdentifier()));
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String getConfirmationString() {
        return getString("Action.delete");
    }

    /**
     * Does nothing.
     */
    @Override
    public void onCancel() {
    }

    /**
     * Removes the article of the default model.
     *
     * @param target target that produces an Ajax response
     */
    @Override
    @SuppressWarnings("unused")
    public void onConfirm(AjaxRequestTarget target) {
        new ArticlePlaceholderService().remove((ArticlePlaceholder) getDefaultModelObject());

        if (dataTable != null) {
            target.add(dataTable);
        }

        if (container != null) {
            target.add(container);
        }
    }
}