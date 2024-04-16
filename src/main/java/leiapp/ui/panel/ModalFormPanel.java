package leiapp.ui.panel;

import org.apache.wicket.MarkupContainer;
import org.apache.wicket.ajax.AjaxRequestTarget;
import org.apache.wicket.ajax.markup.html.AjaxLink;
import org.apache.wicket.ajax.markup.html.form.AjaxButton;
import org.apache.wicket.markup.html.WebMarkupContainer;
import org.apache.wicket.markup.html.basic.Label;
import org.apache.wicket.markup.html.form.Form;
import org.apache.wicket.markup.html.panel.Panel;
import org.apache.wicket.model.CompoundPropertyModel;

/**
 * A panel containing a modal window with a form.
 *
 * @param <T> class type
 */
public abstract class ModalFormPanel<T> extends Panel {
    /**
     * Available dialog types.
     */
    public enum DialogType {
        CONFIRM_CANCEL, CANCEL
    }

    /**
     * Dialog type of the modal form panel.
     */
    private final DialogType dialogType;

    /**
     * ID of the modal window.
     */
    protected final String modalWindowId;

    /**
     * The body of the modal window.
     */
    private final WebMarkupContainer body;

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
        this(id, DialogType.CONFIRM_CANCEL);
    }

    /**
     * Creates a modal window with a form.
     *
     * @param id         ID of the panel
     * @param dialogType dialog type of the panel
     */
    protected ModalFormPanel(String id, DialogType dialogType) {
        super(id);
        setOutputMarkupId(true);

        this.dialogType = dialogType;
        modalWindowId = id + "-window";
        container = new WebMarkupContainer("modalWindow");
        body = new WebMarkupContainer("modalBody");
        form = new Form<>("form");

        container.setMarkupId(modalWindowId);
        container.add(body);
        body.add(form);
        add(container);
    }

    /**
     * Called when a modal window panel is initialized.
     */
    @Override
    protected void onInitialize() {
        super.onInitialize();
        AjaxButton confirmButton = new ConfirmButton(getForm());

        if (dialogType.equals(DialogType.CANCEL)) {
            confirmButton.setVisible(false);
        }

        confirmButton.add(new Label("modalConfirm", getConfirmationString()));
        container.add(new Label("modalTitle", getTitleString()));
        container.add(new CancelButton());
        container.add(new CloseButton());
        container.add(confirmButton);
    }

    /**
     * Called when a modal window panel is configured.
     */
    @Override
    protected void onConfigure() {
        super.onConfigure();
        container.addOrReplace(new Label("modalTitle", getTitleString()));
    }

    /**
     * Returns the body of the modal window.
     *
     * @return A WebMarkupContainer.
     */
    public WebMarkupContainer getBody() {
        return body;
    }

    /**
     * Returns the form of the modal window.
     *
     * @return A form.
     */
    public Form<?> getForm() {
        return form;
    }

    /**
     * Hides a modal window.
     *
     * @param target target that produces an Ajax response
     */
    public void hide(AjaxRequestTarget target) {
        target.appendJavaScript("jQuery('#" + modalWindowId + "').modal({backdrop: 'static'});");
        target.appendJavaScript("jQuery('#" + modalWindowId + "').modal('hide');");
    }

    /**
     * Shows a modal window and replaces form content.
     *
     * @param target target that produces an Ajax response
     * @param model  model of the default object model
     */
    public void show(AjaxRequestTarget target, CompoundPropertyModel<T> model) {
        getForm().setDefaultModel(model);
        target.add(this);
        target.appendJavaScript("jQuery('#" + modalWindowId + "').modal({backdrop: 'static'});");
        target.appendJavaScript("jQuery('#" + modalWindowId + "').modal('show');");
    }

    /**
     * Shows a modal window.
     *
     * @param target target that produces an Ajax response
     */
    public void show(AjaxRequestTarget target) {
        target.add(this);
        target.appendJavaScript("jQuery('#" + modalWindowId + "').modal({backdrop: 'static'});");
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
     * Called when the modal dialog is canceled.
     *
     * @param target target that produces an Ajax response
     */
    @SuppressWarnings("EmptyMethod")
    protected abstract void onCancel(AjaxRequestTarget target);

    /**
     * Called when the modal dialog is confirmed.
     *
     * @param target target that produces an Ajax response
     * @param form   form of the modal window
     */
    @SuppressWarnings("unused")
    protected abstract void onConfirm(AjaxRequestTarget target, Form<?> form);

    /**
     * Callen the modal dialog fails to validate.
     *
     * @param target target that produces an Ajax response
     * @param form   form of the modal window
     */
    protected abstract void onError(AjaxRequestTarget target, Form<?> form);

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
            ModalFormPanel.this.onCancel(target);
            getForm().setDefaultModel(null);
            getForm().clearInput();
            target.appendJavaScript("jQuery('#" + modalWindowId + "').modal('hide');");
        }
    }

    /**
     * Closes the dialog when clicked.
     */
    private class CloseButton extends AjaxLink<Void> {
        /**
         * Creates a button.
         */
        public CloseButton() {
            super("closeButton");
        }

        /**
         * Called when the button is clicked.
         *
         * @param target target that produces an Ajax response
         */
        @Override
        public void onClick(AjaxRequestTarget target) {
            ModalFormPanel.this.onCancel(target);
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
         * Called on error
         *
         * @param target request target
         */
        @Override
        protected void onError(AjaxRequestTarget target) {
            ModalFormPanel.this.onError(target, getForm());
        }

        /**
         * Called when the button is clicked.
         *
         * @param target target that produces an Ajax response
         */
        @Override
        public void onSubmit(AjaxRequestTarget target) {
            ModalFormPanel.this.onConfirm(target, getForm());
            getForm().setDefaultModel(null);
            getForm().clearInput();
            target.appendJavaScript("jQuery('#" + modalWindowId + "').modal('hide');");
        }
    }
}
