package leiapp.ui.panel;

import org.apache.wicket.ajax.AjaxRequestTarget;
import org.apache.wicket.ajax.markup.html.AjaxLink;
import org.apache.wicket.ajax.markup.html.form.AjaxButton;
import org.apache.wicket.markup.ComponentTag;
import org.apache.wicket.markup.html.WebMarkupContainer;
import org.apache.wicket.markup.html.basic.Label;
import org.apache.wicket.markup.html.form.Form;
import org.apache.wicket.model.CompoundPropertyModel;

/**
 * A panel for off-canvas form content.
 *
 * @param <T> class type
 */
public abstract class OffCanvasFormPanel<T> extends OffCanvasPanel<T> {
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
     * Form of the panel.
     */
    private final Form<T> form;

    /**
     * Footer of the panel.
     */
    private final WebMarkupContainer footer;

    /**
     * Creates an off-canvas panel.
     *
     * @param id ID of panel
     */
    public OffCanvasFormPanel(String id, DialogType dialogType) {
        this(id, Dimension.AUTO, Orientation.END, Size.NONE, dialogType);
    }

    /**
     * Creates an off-canvas panel.
     *
     * @param id          ID of panel
     * @param orientation orientation of the panel
     */
    public OffCanvasFormPanel(String id, Dimension dimension, Orientation orientation, Size size,
                              DialogType dialogType) {
        super(id, dimension, orientation, size);

        WebMarkupContainer body = getBody();
        WebMarkupContainer container = getContainer();
        footer = new WebMarkupContainer("footer") {
            @Override
            protected void onComponentTag(ComponentTag tag) {
                super.onComponentTag(tag);
                setTagSize(tag, size);
            }
        };
        this.dialogType = dialogType;
        form = new Form<>("form");

        body.add(form);
        container.add(footer);
    }

    /**
     * Called when a modal window panel is initialized.
     */
    @Override
    protected void onInitialize() {
        super.onInitialize();
        WebMarkupContainer footer = getFooter();
        WebMarkupContainer header = getHeader();
        AjaxButton confirmButton = new ConfirmButton(getForm());

        if (dialogType.equals(DialogType.CANCEL)) {
            confirmButton.setVisible(false);
        }

        confirmButton.add(new Label("modalConfirm", getConfirmationString()));
        footer.add(new CancelButton());
        footer.add(confirmButton);
        header.add(new CloseButton());
    }

    /**
     * Returns the button text of the confirmation button.
     *
     * @return A confirmation string.
     */
    protected abstract String getConfirmationString();

    /**
     * Returns the footer of the panel.
     *
     * @return A WebMarkupContainer.
     */
    public WebMarkupContainer getFooter() {
        return footer;
    }

    /**
     * Returns the form of the panel.
     *
     * @return A form.
     */
    public Form<?> getForm() {
        return form;
    }

    /**
     * Updates the content of the panel body.
     */
    @Override
    protected void updateContent() {
        // the body content is changed somewhere else
    }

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
     * Shows a modal window and replaces content.
     *
     * @param target target that produces an Ajax response
     * @param model  model of the default object model
     */
    @Override
    public void show(AjaxRequestTarget target, CompoundPropertyModel<T> model) {
        getForm().setDefaultModel(model);
        updateContent();
        target.add(this);
        target.appendJavaScript("new bootstrap.Offcanvas('#" + offCanvasPanelId + "').show();");
    }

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
            OffCanvasFormPanel.this.onCancel(target);
            getForm().setDefaultModel(null);
            getForm().clearInput();
            hide(target);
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
            OffCanvasFormPanel.this.onCancel(target);
            getForm().setDefaultModel(null);
            getForm().clearInput();
            hide(target);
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
            OffCanvasFormPanel.this.onError(target, getForm());
        }

        /**
         * Called when the button is clicked.
         *
         * @param target target that produces an Ajax response
         */
        @Override
        public void onSubmit(AjaxRequestTarget target) {
            OffCanvasFormPanel.this.onConfirm(target, getForm());
            getForm().setDefaultModel(null);
            getForm().clearInput();
            hide(target);
        }
    }
}
