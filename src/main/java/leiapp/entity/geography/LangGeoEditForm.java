package leiapp.entity.geography;

import leiapp.entity.sector.Sector;
import leiapp.entity.sector.SectorChoiceBuilder;
import leiapp.ui.panel.ModalMessagePanel;
import org.apache.wicket.Page;
import org.apache.wicket.ajax.AjaxRequestTarget;
import org.apache.wicket.ajax.markup.html.AjaxLink;
import org.apache.wicket.markup.html.form.*;
import org.apache.wicket.model.IModel;
import org.apache.wicket.validation.IValidatable;
import org.apache.wicket.validation.IValidator;
import org.apache.wicket.validation.ValidationError;

import java.util.List;

/**
 * A form for editing language geography entities.
 */
class LangGeoEditForm extends Form<LangGeo> {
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
    public LangGeoEditForm(IModel<LangGeo> model, Class<? extends Page> nextPageClass) {
        super("langGeoEditForm", model);
        this.nextPageClass = nextPageClass;

        DropDownChoice<Sector> sectorChoice = new SectorChoiceBuilder(this).build();
        RequiredTextField<String> areaTextField = new RequiredTextField<>("area");
        TextField<String> pointTextField = new TextField<>("point");

        add(sectorChoice);
        add(areaTextField);
        add(new NumberTextField<>("code1").setRequired(true));
        add(new NumberTextField<>("code2"));
        add(new TextArea<>("comment"));
        add(new TextField<>("languageName"));
        add(new TextArea<>("languageName2009"));
        add(new TextField<>("oldArea"));
        add(new TextField<>("oldCode1"));
        add(new TextField<>("oldCode2"));
        add(new TextField<>("oldPoint"));
        add(new TextField<>("originalCode"));
        add(pointTextField);
        add(new TextField<>("sources"));

        add(new CancelButton());
        add(new DeleteButton(model).setVisible(!(isLangGeoTransient(model))));
        areaTextField.add(new UniqueAreaValidator(getModel()));
        pointTextField.add(new UniquePointValidator(getModel()));
    }

    /**
     * Checks if a language geography model is transient.
     *
     * @param model language geography model that is checked
     * @return True if a language geography model is transient; false otherwise.
     */
    private Boolean isLangGeoTransient(IModel<LangGeo> model) {
        return new LangGeoService().isTransient(model.getObject());
    }

    /**
     * Called on form submit.
     */
    @Override
    protected void onSubmit() {
        LangGeoService langGeoService = new LangGeoService();
        LangGeo langGeo = getModelObject();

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
    private final class CancelButton extends AjaxLink<LangGeo> {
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
    private static final class DeleteButton extends AjaxLink<LangGeo> {
        /**
         * Creates a delete button.
         *
         * @param model model which is deleted by the button
         */
        private DeleteButton(IModel<LangGeo> model) {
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

    /**
     * Validates a language geography entity’s area against other existent langGeos.
     */
    private static class UniqueAreaValidator implements IValidator<String> {
        /**
         * Language geography model that is edited.
         */
        private final IModel<LangGeo> model;

        /**
         * Creates a validator.
         *
         * @param model language geography model that is edited
         */
        public UniqueAreaValidator(IModel<LangGeo> model) {
            this.model = model;
        }

        /**
         * Validates value of a form component.
         *
         * @param validatable IValidatable instance that is validated
         */
        @Override
        public void validate(IValidatable<String> validatable) {
            ValidationError error = new ValidationError();
            LangGeoService langGeoService = new LangGeoService();
            List<LangGeo> langGeos = langGeoService.findByArea(validatable.getValue());

            for (LangGeo langGeo : langGeos) {
                if (langGeoService.isTransient(model.getObject())) {
                    error.addKey("LangGeoEditForm.area-is-non-unique");
                } else if (!(langGeo.equals(model.getObject()))) {
                    error.addKey("LangGeoEditForm.area-is-non-unique");
                }

                if (!(error.getKeys().isEmpty())) {
                    validatable.error(error);
                    break;
                }
            }
        }
    }

    /**
     * Validates a language geography entity’s point against other existent langGeos.
     */
    private static class UniquePointValidator implements IValidator<String> {
        /**
         * Language geography model that is edited.
         */
        private final IModel<LangGeo> model;

        /**
         * Creates a validator.
         *
         * @param model language geography model that is edited
         */
        public UniquePointValidator(IModel<LangGeo> model) {
            this.model = model;
        }

        /**
         * Validates value of a form component.
         *
         * @param validatable IValidatable instance that is validated
         */
        @Override
        public void validate(IValidatable<String> validatable) {
            ValidationError error = new ValidationError();
            LangGeoService langGeoService = new LangGeoService();
            List<LangGeo> langGeos = langGeoService.findByPoint(validatable.getValue());

            for (LangGeo langGeo : langGeos) {
                if (langGeoService.isTransient(model.getObject())) {
                    error.addKey("LangGeoEditForm.point-is-non-unique");
                } else if (!(langGeo.equals(model.getObject()))) {
                    error.addKey("LangGeoEditForm.point-is-non-unique");
                }

                if (!(error.getKeys().isEmpty())) {
                    validatable.error(error);
                    break;
                }
            }
        }
    }
}
