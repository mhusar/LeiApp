package leiapp.entity.bibliography.composite;

import leiapp.entity.atom.Atom;
import leiapp.entity.atom.AtomService;
import leiapp.entity.bibliography.BibliographyDatum;
import leiapp.entity.bibliography.BibliographyDatumService;
import leiapp.entity.dating.Dating;
import leiapp.entity.dating.DatingService;
import leiapp.entity.geography.LangGeo;
import leiapp.entity.geography.LangGeoService;
import org.apache.wicket.ajax.AjaxRequestTarget;
import org.apache.wicket.authorization.Action;
import org.apache.wicket.authroles.authorization.strategies.role.annotations.AuthorizeAction;
import org.apache.wicket.extensions.markup.html.repeater.data.table.DataTable;
import org.apache.wicket.markup.html.WebMarkupContainer;
import org.apache.wicket.model.IModel;

/**
 * A panel containing a modal window dialog to search bibliography data entries.
 */
@AuthorizeAction(action = Action.RENDER, roles = {"SIGNED_IN"})
public class BibliographySearchPanel2 extends BaseBibliographySearchPanel {
    /**
     * Model of an atom object.
     */
    private IModel<Atom> atomModel;

    /**
     * A data table.
     */
    private final DataTable<Atom, String> dataTable;

    /**
     * A container with data table controls.
     */
    private final WebMarkupContainer container;

    /**
     * Creates a modal window with a form.
     *
     * @param dataTable data table that is refreshed
     * @param container a container with data table controls.
     */
    public BibliographySearchPanel2(DataTable<Atom, String> dataTable, WebMarkupContainer container) {
        super("bibliographySearchPanel2");
        this.dataTable = dataTable;
        this.container = container;
    }

    /**
     * Called when a model is selected.
     *
     * @param target target that produces an Ajax response
     * @param model the selected model
     */
    @Override
    protected void onSelect(AjaxRequestTarget target, IModel<CompositeBibliography> model) {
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

        new AtomService().merge(atomModel.getObject());
        target.add(dataTable);
        target.add(container);
        hide(target);
    }

    /**
     * Sets the current atom model
     *
     * @param atomModel model of an atom
     */
    public void setAtomModel(IModel<Atom> atomModel) {
        this.atomModel = atomModel;
    }
}
