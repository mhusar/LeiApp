package leiapp.entity.xml.tag;

import leiapp.entity.xml.document.Document;
import org.apache.wicket.ajax.AjaxRequestTarget;
import org.apache.wicket.ajax.markup.html.AjaxLink;
import org.apache.wicket.markup.html.form.CheckBox;
import org.apache.wicket.markup.html.form.Form;
import org.apache.wicket.markup.html.form.RequiredTextField;
import org.apache.wicket.markup.html.form.TextField;
import org.apache.wicket.model.IModel;
import org.apache.wicket.validation.IValidatable;
import org.apache.wicket.validation.IValidator;
import org.apache.wicket.validation.ValidationError;

import java.util.List;

/**
 * A form for editing tags.
 */
class TagEditForm extends Form<Tag> {
    /**
     * Parent document of tags.
     */
    private final IModel<Document> documentModel;

    /**
     * Creates a tag edit form.
     *
     * @param model edited tag model
     */
    public TagEditForm(IModel<Tag> model, IModel<Document> documentModel) {
        super("tagEditForm", model);
        this.documentModel = documentModel;
    }

    /**
     * Called when a tag edit form is initialized.
     */
    @Override
    protected void onInitialize() {
        super.onInitialize();

        TextField<String> nameTextField = new RequiredTextField<>("name");
        CheckBox selfClosingCheckBox = new CheckBox("selfClosing");

        add(nameTextField.setOutputMarkupId(true));
        add(selfClosingCheckBox);
        add(new CancelButton());
        add(new DeleteButton(getModel()));

        nameTextField.add(new UniqueNameValidator(getModel()));
    }

    /**
     * Called on form submit.
     */
    @Override
    protected void onSubmit() {
        TagService tagService = new TagService(documentModel.getObject());
        Tag tag = getModelObject();

        if (tagService.isTransient(tag)) {
            tagService.persist(tag);
        } else {
            tagService.merge(tag);
        }
    }

    /**
     * A button which cancels the editing of a tag.
     */
    private final class CancelButton extends AjaxLink<Tag> {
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
            setResponsePage(new TagEditPage(documentModel));
        }
    }

    /**
     * A button which deletes a tag.
     */
    private final class DeleteButton extends AjaxLink<Tag> {
        /**
         * Creates a delete button.
         *
         * @param model model which is deleted by the button
         */
        private DeleteButton(IModel<Tag> model) {
            super("deleteButton", model);
        }

        /**
         * Called on button click.
         *
         * @param target target that produces an Ajax response
         */
        @Override
        public void onClick(AjaxRequestTarget target) {
            new TagService(documentModel.getObject()).remove(getModelObject());
            setResponsePage(new TagEditPage(documentModel));
        }
    }

    /**
     * Validates a tag’s name against other existent tags.
     */
    private static class UniqueNameValidator implements IValidator<String> {
        /**
         * Tag model that is edited.
         */
        private final IModel<Tag> model;

        /**
         * Creates a name validator.
         *
         * @param model tag model that is edited
         */
        public UniqueNameValidator(IModel<Tag> model) {
            this.model = model;
        }

        /**
         * Validates the value of a form component.
         *
         * @param validatable IValidatable instance that is validated
         */
        @Override
        public void validate(IValidatable<String> validatable) {
            ValidationError error = new ValidationError();
            TagService tagService = new TagService(model.getObject().getDocument());
            List<Tag> tags = tagService.findByName(validatable.getValue());

            for (Tag tag : tags) {
                if (tagService.isTransient(model.getObject())) {
                    if (tag != null) {
                        error.addKey("TagEditForm.name-is-non-unique");
                    }
                } else if (tag != null) {
                    if (!(tag.equals(model.getObject()))) {
                        error.addKey("TagEditForm.name-is-non-unique");
                    }
                }

                if (!(error.getKeys().isEmpty())) {
                    validatable.error(error);
                    break;
                }
            }
        }
    }
}
