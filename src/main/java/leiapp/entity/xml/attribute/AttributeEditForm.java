package leiapp.entity.xml.attribute;

import leiapp.entity.xml.tag.Tag;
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
 * A form for editing attributes.
 */
class AttributeEditForm extends Form<Attribute> {
    /**
     * Parent tag of attributes.
     */
    private final IModel<Tag> tagModel;

    /**
     * Creates an attribute edit form.
     *
     * @param model edited attribute model
     */
    public AttributeEditForm(IModel<Attribute> model, IModel<Tag> tagModel) {
        super("attributeEditForm", model);
        this.tagModel = tagModel;
    }

    /**
     * Called when an attribute edit form is initialized.
     */
    @Override
    protected void onInitialize() {
        super.onInitialize();

        TextField<String> nameTextField = new RequiredTextField<>("name");
        CheckBox requiredCheckBox = new CheckBox("required");

        add(nameTextField.setOutputMarkupId(true));
        add(requiredCheckBox);
        add(new CancelButton());
        add(new DeleteButton(getModel()));

        nameTextField.add(new UniqueNameValidator(getModel()));
    }

    /**
     * Called on form submit.
     */
    @Override
    protected void onSubmit() {
        AttributeService attributeService = new AttributeService(tagModel.getObject());
        Attribute attribute = getModelObject();

        if (attributeService.isTransient(attribute)) {
            attributeService.persist(attribute);
        } else {
            attributeService.merge(attribute);
        }
    }

    /**
     * A button which cancels the editing of an attribute.
     */
    private final class CancelButton extends AjaxLink<Attribute> {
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
            setResponsePage(new AttributeEditPage(tagModel));
        }
    }

    /**
     * A button which deletes an attribute.
     */
    private final class DeleteButton extends AjaxLink<Attribute> {
        /**
         * Creates a delete button.
         *
         * @param model model which is deleted by the button
         */
        private DeleteButton(IModel<Attribute> model) {
            super("deleteButton", model);
        }

        /**
         * Called on button click.
         *
         * @param target target that produces an Ajax response
         */
        @Override
        public void onClick(AjaxRequestTarget target) {
            new AttributeService(tagModel.getObject()).remove(getModelObject());
            setResponsePage(new AttributeEditPage(tagModel));
        }
    }

    /**
     * Validates an attribute’s name against other existent attributes.
     */
    private static class UniqueNameValidator implements IValidator<String> {
        /**
         * Attribute model that is edited.
         */
        private final IModel<Attribute> model;

        /**
         * Creates a name validator.
         *
         * @param model attribute model that is edited
         */
        public UniqueNameValidator(IModel<Attribute> model) {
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
            AttributeService attributeService = new AttributeService(model.getObject().getTag());
            List<Attribute> attributes = attributeService.findByName(validatable.getValue());

            for (Attribute attribute : attributes) {
                if (attributeService.isTransient(model.getObject())) {
                    if (attribute != null) {
                        error.addKey("AttributeEditForm.name-is-non-unique");
                    }
                } else if (attribute != null) {
                    if (!(attribute.equals(model.getObject()))) {
                        error.addKey("AttributeEditForm.name-is-non-unique");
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
