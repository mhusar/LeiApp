package leiapp.ui.repeater;

import org.apache.wicket.ajax.AjaxRequestTarget;
import org.apache.wicket.ajax.markup.html.AjaxLink;
import org.apache.wicket.markup.ComponentTag;
import org.apache.wicket.markup.html.basic.Label;
import org.apache.wicket.markup.repeater.Item;
import org.apache.wicket.markup.repeater.RefreshingView;
import org.apache.wicket.model.IModel;

/**
 * A refreshing list view with embedded links.
 *
 * @param <T>
 */
public abstract class ListView<T> extends RefreshingView<T> {
    /**
     * Creates a list view.
     *
     * @param id    component ID
     * @param model default model
     */
    public ListView(String id, IModel<T> model) {
        super(id, model);
        setOutputMarkupId(true);
    }

    /**
     * Indicates if the model object is enabled.
     *
     * @param model model of list item
     * @return True or false.
     */
    protected abstract boolean isEnabled(IModel<T> model);

    /**
     * Creates a label string for a link.
     *
     * @param model model of list item
     * @return A label string.
     */
    protected abstract String newLabelString(IModel<T> model);

    /**
     * @param target request target
     * @param model  model of list item
     */
    protected abstract void onClick(AjaxRequestTarget target, IModel<T> model);

    /**
     * Populates a list item.
     *
     * @param item list item
     */
    @Override
    protected void populateItem(Item<T> item) {
        AjaxLink<T> link;
        String linkClass;

        if (getDefaultModel() != null && item.getModelObject().equals(getDefaultModelObject())) {
            linkClass = "list-group-item active";
        } else if (!isEnabled(item.getModel())) {
            linkClass = "list-group-item bg-light text-muted pe-none";
        } else {
            linkClass = "list-group-item";
        }

        link = new Link(item.getModel(), linkClass);

        link.add(new Label("label", newLabelString(item.getModel())));
        item.add(link);
    }

    /**
     * A link embedded in a list item.
     */
    public class Link extends AjaxLink<T> {
        private final String linkClass;

        /**
         * Creates a link.
         *
         * @param model     link model
         * @param linkClass link class
         */
        public Link(IModel<T> model, String linkClass) {
            super("link", model);
            this.linkClass = linkClass;
        }

        /**
         * Called when a link is clicked.
         *
         * @param target request target
         */
        @Override
        @SuppressWarnings("unchecked")
        public void onClick(AjaxRequestTarget target) {
            ListView.this.setDefaultModel(getDefaultModel());
            ListView.this.onClick(target, (IModel<T>) getDefaultModel());
            target.add(ListView.this.getParent());
        }

        /**
         * Processes the component tag.
         *
         * @param tag component tag
         */
        @Override
        protected void onComponentTag(ComponentTag tag) {
            super.onComponentTag(tag);
            tag.put("class", linkClass);
        }
    }
}
