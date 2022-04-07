package leiapp.ui.panel;

import org.apache.wicket.MarkupContainer;
import org.apache.wicket.ajax.AjaxRequestTarget;
import org.apache.wicket.ajax.markup.html.AjaxLink;
import org.apache.wicket.ajax.markup.html.form.AjaxButton;
import org.apache.wicket.extensions.ajax.markup.html.IndicatingAjaxLink;
import org.apache.wicket.markup.html.WebMarkupContainer;
import org.apache.wicket.markup.html.basic.Label;
import org.apache.wicket.markup.html.form.Form;
import org.apache.wicket.markup.html.panel.Panel;
import org.apache.wicket.model.CompoundPropertyModel;
import org.apache.wicket.model.IModel;

/**
 * A panel containing a modal window with a form.
 *
 * @param <T> class type
 */
public abstract class ModalFormPanel<T> extends Panel {
    /**
     * ID of the modal window.
     */
    private final String modalWindowId;

    /**
     * Container for modal window.
     */
    private final MarkupContainer container;

    /**
     * Form of the panel.
     */
    protected final Form<T> form;

    /**
     * Creates a modal window with a form.
     *
     * @param id ID of the panel
     */
    protected ModalFormPanel(String id) {
        super(id);
        setOutputMarkupId(true);

        modalWindowId = id + "-window";
        container = new WebMarkupContainer("modalWindow");
        form = new Form<>("form");

        container.setMarkupId(modalWindowId);
        container.add(form);
        add(container);
    }

    /**
     * Called when a modal window panel is initialized.
     */
    @Override
    protected void onInitialize() {
        super.onInitialize();
        container.add(new Label("modalTitle", getTitleString()));
        container.add(new CancelButton());
        container.add(new ConfirmButton(getForm()).add(new Label("modalConfirm", getConfirmationString())));
    }

    /**
     * Returns the form of the modal window.
     *
     * @return a form
     */
    protected Form<?> getForm() {
        return form;
    }

    /**
     * Shows a modal window and replaces the message label.
     *
     * @param target target that produces an Ajax response
     * @param model  model of the default object model
     */
    public void show(AjaxRequestTarget target, CompoundPropertyModel<T> model) {
        getForm().setDefaultModel(model);
        target.add(this);
        target.appendJavaScript("jQuery('#" + modalWindowId + "').modal('show');");
    }

    /**
     * Returns the title of the modal window.
     *
     * @return A title string.
     */
    protected abstract String getTitleString();

    /**
     * Returns the button text of the confirmation button.
     *
     * @return A confirmation string.
     */
    protected abstract String getConfirmationString();

    /**
     * Returns the markup ID of the Ajax indicator.
     * Override this to set a markup id.
     *
     * @return A component markup id.
     * @see ConfirmButton#getAjaxIndicatorMarkupId
     */
    @SuppressWarnings("SameReturnValue")
    protected String getAjaxIndicatorMarkupId() {
        return null;
    }

    /**
     * Called when the modal dialog is canceled.
     */
    @SuppressWarnings("EmptyMethod")
    protected abstract void onCancel();

    /**
     * Called when the modal dialog is confirmed.
     *
     * @param target target that produces an Ajax response
     * @param form form of the modal window
     */
    @SuppressWarnings("unused")
    protected abstract void onConfirm(AjaxRequestTarget target, Form<?> form);

    /**
     * Cancels the dialog when clicked.
     */
    private class CancelButton extends AjaxLink<Void> {
        /**
         * Creates a button.
         */
        public CancelButton() {
            super("cancelButton");
        }

        /**
         * Called when the button is clicked.
         *
         * @param target target that produces an Ajax response
         */
        @Override
        public void onClick(AjaxRequestTarget target) {
            onCancel();
            getForm().setDefaultModel(null);
            getForm().clearInput();
            target.appendJavaScript("jQuery('#" + modalWindowId + "').modal('hide');");
        }
    }

    /**
     * Confirms the dialog when clicked.
     */
    private class ConfirmButton extends AjaxButton {
        /**
         * Creates a button.
         */
        public ConfirmButton(Form<?> form) {
            super("confirmButton", form);
        }

        /**
         * Called when the button is clicked.
         *
         * @param target target that produces an Ajax response
         */
        @Override
        public void onSubmit(AjaxRequestTarget target) {
            onConfirm(target, getForm());
            getForm().setDefaultModel(null);
            getForm().clearInput();
            target.appendJavaScript("jQuery('#" + modalWindowId + "').modal('hide');");
        }
    }
}
