package leiapp.entity.inventory;

import leiapp.entity.article.Article;
import leiapp.entity.article.ArticleService;
import leiapp.ui.table.RowSelectBehavior;
import org.apache.wicket.ajax.AjaxRequestTarget;
import org.apache.wicket.ajax.form.AjaxFormComponentUpdatingBehavior;
import org.apache.wicket.ajax.markup.html.form.AjaxButton;
import org.apache.wicket.ajax.markup.html.form.AjaxCheckBox;
import org.apache.wicket.authorization.Action;
import org.apache.wicket.authroles.authorization.strategies.role.annotations.AuthorizeAction;
import org.apache.wicket.markup.html.WebMarkupContainer;
import org.apache.wicket.markup.html.basic.Label;
import org.apache.wicket.markup.html.form.Form;
import org.apache.wicket.markup.html.form.TextField;
import org.apache.wicket.markup.html.panel.Panel;
import org.apache.wicket.markup.repeater.Item;
import org.apache.wicket.markup.repeater.data.DataView;
import org.apache.wicket.markup.repeater.data.IDataProvider;
import org.apache.wicket.markup.repeater.data.ListDataProvider;
import org.apache.wicket.model.IModel;
import org.apache.wicket.model.Model;
import org.apache.wicket.model.PropertyModel;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/**
 * An index panel that lists inventories of an article in a data table.
 */
@AuthorizeAction(action = Action.RENDER, roles = {"SIGNED_IN"})
public class InventoryIndexPanel extends Panel {
    /**
     * Model of the parent article.
     */
    IModel<Article> model;

    /**
     * A data provider for article inventories.
     */
    IDataProvider<Inventory> dataProvider;

    /**
     * An inventory auto-complete textfield used to select users.
     */
    private final InventoryAutoCompleteTextField inventoryTextField;

    /**
     * A data view of inventories of an article.
     */
    private final DataView<Inventory> inventoryDataView;

    /**
     * The container of the data view for inventories.
     */
    private final WebMarkupContainer inventoryDataViewContainer;

    /**
     * Creates an inventory index panel.
     *
     * @param id ID of the panel
     * @param model model of an article
     */
    public InventoryIndexPanel(String id, IModel<Article> model) {
        super(id);

        this.model = model;
        dataProvider = new ArticleInventoryDataProvider(model);
        inventoryTextField = new InventoryAutoCompleteTextField("inventory", new Model<>(null));
        inventoryDataView = new InventoryDataView(dataProvider);
        inventoryDataViewContainer = new WebMarkupContainer("inventoryDataViewContainer");
        Form<Inventory> form = new Form<>("form");

        form.add(inventoryTextField);
        form.add(new AddInventoryButton());
        form.add(new RemoveInventoriesButton());
        inventoryDataViewContainer.add(inventoryDataView);
        add(inventoryDataViewContainer.setOutputMarkupId(true));
        add(form);
    }

    /**
     * A button which adds an inventory to inventories of an article.
     */
    private final class AddInventoryButton extends AjaxButton {
        /**
         * Creates an add inventory button.
         */
        public AddInventoryButton() {
            super("addInventoryButton");
        }

        /**
         * Called on submit.
         *
         * @param target target that produces an Ajax response
         */
        @Override
        protected void onSubmit(AjaxRequestTarget target) {
            Inventory inventory = inventoryTextField.getModelObject();

            if (inventory != null) {
                modelChanging();
                model = Model.of(new ArticleService().addInventory(model.getObject(), inventory));
                modelChanged();
            }

            target.add(inventoryDataViewContainer);
        }
    }

    /**
     * A button which removes an inventories from an article.
     */
    private final class RemoveInventoriesButton extends AjaxButton {
        /**
         * Creates a remove inventories button.
         */
        public RemoveInventoriesButton() {
            super("removeInventoriesButton");
        }

        /**
         * Called on submit.
         *
         * @param target target that produces an Ajax response
         */
        @Override
        protected void onSubmit(AjaxRequestTarget target) {
            Iterator<Item<Inventory>> items = inventoryDataView.getItems();
            List<Inventory> inventoriesToRemove = new ArrayList<>();

            while (items.hasNext()) {
                Item<Inventory> item = items.next();

                if (item.getModelObject().getSelected()) {
                    inventoriesToRemove.add(item.getModelObject());
                }
            }

            if (inventoriesToRemove.size() > 0) {
                modelChanging();
                model = Model.of(new ArticleService().removeInventories(model.getObject(), inventoriesToRemove));
                modelChanged();
            }

            target.add(inventoryDataViewContainer);
        }
    }

    /**
     * A data provider for article inventories.
     */
    private static class ArticleInventoryDataProvider extends ListDataProvider<Inventory> {
        /**
         * Model of the parent article.
         */
        IModel<Article> model;

        /**
         * Creates a data provider.
         *
         * @param model model of parent article
         */
        public ArticleInventoryDataProvider(IModel<Article> model) {
            this.model = model;
        }

        /**
         * Lazy loads data for data provider.
         *
         * @return A list of inventories.
         */
        @Override
        protected List<Inventory> getData() {
            return new InventoryService().getInventoriesOfArticle(model.getObject());
        }
    }

    /**
     * A data view for inventories.
     */
    private class InventoryDataView extends DataView<Inventory> {
        /**
         * Creates a data view for inventories.
         *
         * @param dataProvider a data provider
         */
        protected InventoryDataView(IDataProvider<Inventory> dataProvider) {
            super("inventoryDataView", dataProvider);
            add(new RowSelectBehavior());
        }

        /**
         * Populates data view items.
         *
         * @param item a data view item
         */
        @Override
        protected void populateItem(Item<Inventory> item) {
            IndexChangeBehavior behavior = new IndexChangeBehavior(item.getModelObject(), item.getIndex());

            item.add(new TextField<>("index", Model.of(item.getIndex())).add(behavior));
            item.add(new Label("name", item.getModelObject().getName()));
            item.add(new AjaxCheckBox("selected", new PropertyModel<>(item.getModelObject(), "selected")) {
                @Override
                protected void onUpdate(AjaxRequestTarget target) {
                }
            });
        }
    }

    /**
     * A change behavior for index text fields.
     */
    private class IndexChangeBehavior extends AjaxFormComponentUpdatingBehavior {
        /**
         * An inventory model.
         */
        private final Inventory inventory;

        /**
         * Index in the list of inventories.
         */
        private final int index;

        /**
         * Creates a behavior.
         *
         * @param inventory an inventory object
         */
        public IndexChangeBehavior(Inventory inventory, int index) {
            super("change");
            this.inventory = inventory;
            this.index = index;
        }

        /**
         * Called on update.
         *
         * @param target target that produces an Ajax response
         */
        @Override
        protected void onUpdate(AjaxRequestTarget target) {
            String input = getFormComponent().getInput();
            InventoryService inventoryService = new InventoryService();
            List<Inventory> articleInventories = inventoryService.getInventoriesOfArticle(model.getObject());

            try {
                int newIndex = Integer.parseInt(input);

                if (newIndex >= 0 && index != newIndex && newIndex < dataProvider.size()) {
                    articleInventories.remove(inventory);
                    articleInventories.add(newIndex, inventory);

                    inventoryService.setInventoriesOfArticle(model.getObject().getId(), articleInventories);
                }
            } catch (NumberFormatException ignored) {
            } finally {
                target.add(inventoryDataViewContainer);
            }
        }
    }
}
