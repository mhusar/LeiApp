package leiapp.entity.bibliography.composite;

import leiapp.entity.atom.Atom;
import leiapp.entity.atom.AtomEditPanel;
import leiapp.entity.bibliography.BibliographyDatum;
import leiapp.entity.bibliography.BibliographyDatumService;
import leiapp.entity.dating.Dating;
import leiapp.entity.dating.DatingService;
import leiapp.entity.geography.LangGeo;
import leiapp.entity.geography.LangGeoService;
import org.apache.wicket.Component;
import org.apache.wicket.ajax.AjaxRequestTarget;
import org.apache.wicket.authorization.Action;
import org.apache.wicket.authroles.authorization.strategies.role.annotations.AuthorizeAction;
import org.apache.wicket.model.IModel;

/**
 * A panel containing a modal window dialog to search bibliography data entries. This is called from another modal form
 * panel.
 */
@AuthorizeAction(action = Action.RENDER, roles = {"SIGNED_IN"})
public class BibliographySearchPanel extends BaseBibliographySearchPanel {
    /**
     * Another modal form panel.
     */
    private final AtomEditPanel atomEditPanel;

    /**
     * Creates a modal window with a form.
     *
     * @param atomEditPanel another modal form panel
     */
    public BibliographySearchPanel(AtomEditPanel atomEditPanel) {
        super("bibliographySearchPanel");

        this.atomEditPanel = atomEditPanel;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    protected void onCancel(AjaxRequestTarget target) {
        hide(target);
        atomEditPanel.show(target);
    }

    /**
     * Called when a model is selected.
     *
     * @param target target that produces an Ajax response
     * @param model the selected model
     */
    @Override
    @SuppressWarnings("unchecked")
    protected void onSelect(AjaxRequestTarget target, IModel<CompositeBibliography> model) {
        IModel<Atom> atomModel = (IModel<Atom>) atomEditPanel.getForm().getDefaultModel();
        Component bibliographyTextField = atomEditPanel.getForm().get("bibliographyDatum");
        Component datingDropChoice = atomEditPanel.getForm().get("dating");
        Component langGeoDropChoice = atomEditPanel.getForm().get("langGeo");
        Integer bibliographyDatumId = model.getObject().getBibliographyDatumId();
        Integer datingId = model.getObject().getDatingId();
        Integer langGeoId = model.getObject().getLangGeoId();

        if (bibliographyDatumId != null) {
            BibliographyDatum bibliographyDatum = new BibliographyDatumService().find(bibliographyDatumId);
            atomModel.getObject().setBibliographyDatum(bibliographyDatum);
        }

        if (datingId != null) {
            Dating dating = new DatingService().find(datingId);
            atomModel.getObject().setDating(dating);
        }

        if (langGeoId != null) {
            LangGeo langGeo = new LangGeoService().find(langGeoId);
            atomModel.getObject().setLangGeo(langGeo);
        }

        hide(target);
        target.add(bibliographyTextField);
        target.add(datingDropChoice);
        target.add(langGeoDropChoice);
        atomEditPanel.show(target);
    }
}
