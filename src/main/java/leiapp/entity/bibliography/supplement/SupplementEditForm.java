package leiapp.entity.bibliography.supplement;

import leiapp.entity.bibliography.Bibliography;
import leiapp.entity.bibliography.BibliographyOrigin;
import leiapp.entity.bibliography.BibliographyOriginChoiceBuilder;
import leiapp.entity.stamp.Stamp;
import leiapp.ui.panel.FeedbackPanel;
import leiapp.ui.panel.ModalMessagePanel;
import org.apache.wicket.Page;
import org.apache.wicket.ajax.AjaxRequestTarget;
import org.apache.wicket.ajax.markup.html.AjaxLink;
import org.apache.wicket.markup.html.form.*;
import org.apache.wicket.markup.html.form.validation.AbstractFormValidator;
import org.apache.wicket.model.IModel;
import org.apache.wicket.model.Model;
import org.apache.wicket.validation.ValidationError;

import java.util.List;

/**
 * A form for editing bibliography supplement entities.
 */
class SupplementEditForm extends Form<Supplement> {
    /**
     * Class of the next page.
     */
    private final Class<? extends Page> nextPageClass;

    /**
     * Model of supplement object.
     */
    private final IModel<Supplement> model;

    /**
     * Creates a supplement edit form.
     *
     * @param model         supplement model that is edited
     * @param nextPageClass class of next page
     */
    public SupplementEditForm(IModel<Supplement> model, Class<? extends Page> nextPageClass) {
        super("supplementEditForm", model);

        this.model = model;
        this.nextPageClass = nextPageClass;
        TextField<String> siglumTextField = new RequiredTextField<>("siglum");
        TextArea<String> descriptionTextArea = new TextArea<>("description");
        DropDownChoice<BibliographyOrigin.Origin> bibliographyOriginChoice = new BibliographyOriginChoiceBuilder(this)
                .build();

        add(siglumTextField);
        add(descriptionTextArea.setRequired(true));
        add(bibliographyOriginChoice);
        add(new CancelButton());
        add(new DeleteButton(model).setVisible(!(isSupplementTransient(model))));
        add(new SupplementValidator(siglumTextField, descriptionTextArea));
    }

    /**
     * Checks if a supplement model is transient.
     *
     * @param model supplement model that is checked
     * @return True if a supplement model is transient; false otherwise.
     */
    private Boolean isSupplementTransient(IModel<Supplement> model) {
        return new SupplementService().isTransient(model.getObject());
    }

    /**
     * Called on form submit.
     */
    @Override
    protected void onSubmit() {
        SupplementService supplementService = new SupplementService();
        Supplement supplement = getModelObject();

        // TODO: this might change
        // set origin always to CARD
        if (supplement.getOrigin() == null) {
            supplement.setOrigin(BibliographyOrigin.Origin.CARD);
        }

        if (supplementService.isTransient(supplement)) {
            supplementService.persist(supplement);
        } else {
            supplementService.merge(supplement);
        }

        if (nextPageClass != null) {
            setResponsePage(nextPageClass);
            return;
        }

        setResponsePage(SupplementEditPage.class);
    }

    /**
     * A button which cancels the editing of supplement entities.
     */
    private final class CancelButton extends AjaxLink<Supplement> {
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

            setResponsePage(SupplementIndexPage.class);
        }
    }

    /**
     * A button which deletes supplement entities.
     */
    private static final class DeleteButton extends AjaxLink<Supplement> {
        /**
         * Creates a delete button.
         *
         * @param model model which is deleted by the button
         */
        private DeleteButton(IModel<Supplement> model) {
            super("deleteButton", model);
        }

        /**
         * Called on button click.
         *
         * @param target target that produces an Ajax response
         */
        @Override
        public void onClick(AjaxRequestTarget target) {
            ModalMessagePanel supplementDeleteConfirmPanel = (ModalMessagePanel) getPage()
                    .get("supplementDeleteConfirmPanel");
            SupplementService supplementService = new SupplementService();
            Supplement supplement = getModelObject();
            List<Bibliography> bibliographies = supplementService.getBibliographies(supplement);
            List<Stamp> stamps = supplementService.getStamps(supplement);

            if (bibliographies.size() == 0 && stamps.size() == 0) {
                supplementDeleteConfirmPanel.show(target, Model.of(supplement));
            } else {
                FeedbackPanel feedbackPanel = (FeedbackPanel) getPage().get("feedbackPanel");

                if (bibliographies.size() > 0) {
                    error(getString("SupplementEditForm.supplement-has-bibliography-objects"));
                }

                if (stamps.size() > 0) {
                    error(getString("SupplementEditForm.supplement-has-stamp-objects"));
                }

                target.add(feedbackPanel);
            }
        }
    }

    /**
     * A validator for supplement objects.
     */
    private class SupplementValidator extends AbstractFormValidator {
        /**
         * Form components.
         */
        private final FormComponent<?>[] components;

        /**
         * Creates a validator for supplement objects.
         *
         * @param siglumTextField     text field for supplement siglum
         * @param descriptionTextArea textarea for supplement description
         */
        public SupplementValidator(TextField<String> siglumTextField, TextArea<String> descriptionTextArea) {
            components = new FormComponent<?>[]{siglumTextField, descriptionTextArea};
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
         * Validates components of a form.
         *
         * @param form a form
         */
        @Override
        @SuppressWarnings("unchecked")
        public void validate(Form<?> form) {
            TextField<String> siglumTextField = (TextField<String>) components[0];
            TextArea<String> descriptionTextArea = (TextArea<String>) components[1];
            BibliographyOrigin.Origin origin = BibliographyOrigin.Origin.CARD; // origin is always CARD
            String siglum = siglumTextField.getInput();
            String description = descriptionTextArea.getInput();

            if (siglum.equals("") || description.equals("")) {
                ValidationError error = new ValidationError();

                error.addKey("SupplementEditForm.siglum-and-description-are-required");
                siglumTextField.error(error);
            } else {
                Supplement supplement = model.getObject();
                SupplementService supplementService = new SupplementService();

                List<Supplement> foundSupplements = supplementService
                        .findByOriginSiglumAndDescription(origin, siglum, description);

                if (supplementService.isTransient(supplement)) {
                    if (foundSupplements.size() > 0) {
                        ValidationError error = new ValidationError();

                        error.addKey("SupplementEditForm.supplement-is-non-unique");
                        siglumTextField.error(error);
                    }
                } else {
                    if (foundSupplements.size() == 1) {
                        if (!supplement.getId().equals(foundSupplements.get(0).getId())) {
                            ValidationError error = new ValidationError();

                            error.addKey("SupplementEditForm.supplement-is-non-unique");
                            siglumTextField.error(error);
                        }
                    } else {
                        throw new IllegalStateException();
                    }
                }
            }
        }
    }
}
