package leiapp.entity.geography;

import leiapp.ui.panel.ModalMessagePanel;
import org.apache.wicket.Page;
import org.apache.wicket.ajax.AjaxRequestTarget;
import org.apache.wicket.ajax.markup.html.AjaxLink;
import org.apache.wicket.markup.html.form.*;
import org.apache.wicket.model.IModel;

/**
 * A form for editing language geography entities.
 */
class LangGeoEditForm extends Form<LanguageGeography> {
    /**
     * Class of the next page.
     */
    private final Class<? extends Page> nextPageClass;

    /**
     * Creates a language geography edit form.
     *
     * @param model         language geography model that is edited
     * @param nextPageClass class of next page
     */
    public LangGeoEditForm(IModel<LanguageGeography> model, Class<? extends Page> nextPageClass) {
        super("langGeoEditForm", model);
        this.nextPageClass = nextPageClass;

        add(new TextField<>("area"));
        add(new TextArea<>("bibliography"));
        add(new TextField<>("code"));
        add(new TextArea<>("comment"));
        add(new TextField<>("languageName"));
        add(new TextArea<>("languageName2009"));
        add(new TextField<>("oldArea"));
        add(new TextField<>("oldCode1"));
        add(new TextField<>("oldCode2"));
        add(new TextField<>("oldPoint"));
        add(new TextField<>("originalCode"));
        add(new TextField<>("point"));
        add(new TextField<>("sources"));

        add(new CancelButton());
        add(new DeleteButton(model).setVisible(!(isLanguageGeographyTransient(model))));
    }

    /**
     * Checks if a language geography model is transient.
     *
     * @param model language geography model that is checked
     * @return True if a language geography model is transient; false otherwise.
     */
    private Boolean isLanguageGeographyTransient(IModel<LanguageGeography> model) {
        return new LanguageGeographyService().isTransient(model.getObject());
    }

    /**
     * Called on form submit.
     */
    @Override
    protected void onSubmit() {
        LanguageGeographyService langGeoService = new LanguageGeographyService();
        LanguageGeography langGeo = getModelObject();

        if (langGeoService.isTransient(langGeo)) {
            langGeoService.persist(langGeo);
        } else {
            langGeoService.merge(langGeo);
        }

        if (nextPageClass != null) {
            setResponsePage(nextPageClass);
            return;
        }

        setResponsePage(LangGeoEditPage.class);
    }

    /**
     * A button which cancels the editing of a language geography entity.
     */
    private final class CancelButton extends AjaxLink<LanguageGeography> {
        /**
         * Creates a cancel button.
         */
        public CancelButton() {
            super("cancelButton");
        }

        /**
         * Called on button click.
         *
         * @param target target that produces an Ajax response
         */
        @Override
        public void onClick(AjaxRequestTarget target) {
            if (nextPageClass != null) {
                setResponsePage(nextPageClass);
                return;
            }

            setResponsePage(LangGeoIndexPage.class);
        }
    }

    /**
     * A button which deletes a language geography entity.
     */
    private static final class DeleteButton extends AjaxLink<LanguageGeography> {
        /**
         * Creates a delete button.
         *
         * @param model model which is deleted by the button
         */
        private DeleteButton(IModel<LanguageGeography> model) {
            super("deleteButton", model);
        }

        /**
         * Called on button click.
         *
         * @param target target that produces an Ajax response
         */
        @Override
        public void onClick(AjaxRequestTarget target) {
            ModalMessagePanel langGeoDeleteConfirmPanel = (ModalMessagePanel) getPage()
                    .get("langGeoDeleteConfirmPanel");
            langGeoDeleteConfirmPanel.show(target, getModel());
        }
    }
}
