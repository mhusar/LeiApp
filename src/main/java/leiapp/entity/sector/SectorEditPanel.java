package leiapp.entity.sector;

import leiapp.auth.WebSession;
import leiapp.ui.panel.FeedbackPanel;
import leiapp.ui.panel.ModalFormPanel;
import leiapp.ui.tree.SelectableTreeContent;
import org.apache.wicket.ajax.AjaxRequestTarget;
import org.apache.wicket.authorization.Action;
import org.apache.wicket.authroles.authorization.strategies.role.annotations.AuthorizeAction;
import org.apache.wicket.extensions.markup.html.repeater.tree.NestedTree;
import org.apache.wicket.markup.html.form.*;
import org.apache.wicket.model.CompoundPropertyModel;
import java.util.Optional;

/**
 * A panel containing a modal window dialog to edit a sectors.
 */
@AuthorizeAction(action = Action.RENDER, roles = {"SIGNED_IN"})
public class SectorEditPanel extends ModalFormPanel<Sector> {
    /**
     * A nested tree.
     */
    private final NestedTree<Sector> tree;

    /**
     * Manages the selected node of a tree.
     */
    private final SelectableTreeContent<Sector> content;

    /**
     * A feedback panel.
     */
    private final FeedbackPanel feedbackPanel;

    /**
     * Creates a panel.
     *
     * @param tree    nested tree that is refreshed
     * @param content tree content helper
     */
    public SectorEditPanel(NestedTree<Sector> tree, SelectableTreeContent<Sector> content) {
        super("sectorEditPanel");
        this.tree = tree;
        this.content = content;
        feedbackPanel = new FeedbackPanel();
        TextField<String> abbreviationTextField = new TextField<>("abbreviation");
        TextField<String> descriptionTextField = new TextField<>("description");
        TextField<String> nameTextField = new TextField<>("name");

        getForm().add(feedbackPanel);
        getForm().add(abbreviationTextField);
        getForm().add(descriptionTextField);
        getForm().add(nameTextField);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String getTitleString() {
        Sector sector = (Sector) getForm().getDefaultModelObject();
        String titleString;

        if (sector == null) {
            titleString = getString("SectorEditPanel.createTitle");
        } else {
            if (new SectorService().isTransient(sector)) {
                titleString = getString("SectorEditPanel.createTitle");
            } else {
                titleString = getString("SectorEditPanel.editTitle");
            }
        }

        return titleString;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String getConfirmationString() {
        return getString("Action.save");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void onCancel(AjaxRequestTarget target) {
        WebSession.get().clearFeedbackMessages();
        target.add(feedbackPanel);
    }

    /**
     * Persists or merges a sector.
     *
     * @param target target that produces an Ajax response
     */
    @Override
    @SuppressWarnings("unused")
    public void onConfirm(AjaxRequestTarget target, Form<?> form) {
        SectorService sectorService = new SectorService();
        Sector sector = (Sector) getForm().getDefaultModelObject();
        Sector selectedSector = content.getSelected().getObject();

        if (sectorService.isTransient(sector)) {
            sectorService.persist(sector);
            sectorService.addToParent(sector, selectedSector);
        } else {
            Sector mergedSector = sectorService.merge(sector);
            content.select(mergedSector, tree, Optional.of(target));
        }

        tree.expand(selectedSector);
        target.add(tree);
        target.add(feedbackPanel);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    protected void onError(AjaxRequestTarget target, Form<?> form) {
        target.add(feedbackPanel);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void show(AjaxRequestTarget target, CompoundPropertyModel<Sector> model) {
        super.show(target, model);
    }
}