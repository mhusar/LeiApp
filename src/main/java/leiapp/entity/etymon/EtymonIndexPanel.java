package leiapp.entity.etymon;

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
 * An index panel that lists etymons of an article in a data table.
 */
@AuthorizeAction(action = Action.RENDER, roles = {"SIGNED_IN"})
public class EtymonIndexPanel extends Panel {
    /**
     * Model of the parent article.
     */
    IModel<Article> model;

    /**
     * A data provider for article etymons.
     */
    IDataProvider<Etymon> dataProvider;

    /**
     * An etymon auto-complete textfield used to select users.
     */
    private final EtymonAutoCompleteTextField etymonTextField;

    /**
     * A data view of etymons of an article.
     */
    private final DataView<Etymon> etymonDataView;

    /**
     * The container of the data view for etymons.
     */
    private final WebMarkupContainer etymonDataViewContainer;

    /**
     * Creates an etymon index panel.
     *
     * @param id ID of the panel
     * @param model model of an article
     */
    public EtymonIndexPanel(String id, IModel<Article> model) {
        super(id);

        this.model = model;
        dataProvider = new ArticleEtymonDataProvider(model);
        etymonTextField = new EtymonAutoCompleteTextField("etymon", new Model<>(null));
        etymonDataView = new EtymonDataView(dataProvider);
        etymonDataViewContainer = new WebMarkupContainer("etymonDataViewContainer");
        Form<Etymon> form = new Form<>("form");

        form.add(etymonTextField);
        form.add(new AddEtymonButton());
        form.add(new RemoveEtymonsButton());
        etymonDataViewContainer.add(etymonDataView);
        add(etymonDataViewContainer.setOutputMarkupId(true));
        add(form);
    }

    /**
     * A button which adds an etymon to etymons of an article.
     */
    private final class AddEtymonButton extends AjaxButton {
        /**
         * Creates an add etymon button.
         */
        public AddEtymonButton() {
            super("addEtymonButton");
        }

        /**
         * Called on submit.
         *
         * @param target target that produces an Ajax response
         */
        @Override
        protected void onSubmit(AjaxRequestTarget target) {
            Etymon etymon = etymonTextField.getModelObject();

            if (etymon != null) {
                modelChanging();
                model = Model.of(new ArticleService().addEtymon(model.getObject(), etymon));
                modelChanged();
            }

            target.add(etymonDataViewContainer);
        }
    }

    /**
     * A button which removes an etymons from an article.
     */
    private final class RemoveEtymonsButton extends AjaxButton {
        /**
         * Creates a remove etymons button.
         */
        public RemoveEtymonsButton() {
            super("removeEtymonsButton");
        }

        /**
         * Called on submit.
         *
         * @param target target that produces an Ajax response
         */
        @Override
        protected void onSubmit(AjaxRequestTarget target) {
            Iterator<Item<Etymon>> items = etymonDataView.getItems();
            List<Etymon> etymonsToRemove = new ArrayList<>();

            while (items.hasNext()) {
                Item<Etymon> item = items.next();

                if (item.getModelObject().getSelected()) {
                    etymonsToRemove.add(item.getModelObject());
                }
            }

            if (etymonsToRemove.size() > 0) {
                modelChanging();
                model = Model.of(new ArticleService().removeEtymons(model.getObject(), etymonsToRemove));
                modelChanged();
            }

            target.add(etymonDataViewContainer);
        }
    }

    /**
     * A data provider for article etymons.
     */
    private static class ArticleEtymonDataProvider extends ListDataProvider<Etymon> {
        /**
         * Model of the parent article.
         */
        IModel<Article> model;

        /**
         * Creates a data provider.
         *
         * @param model model of parent article
         */
        public ArticleEtymonDataProvider(IModel<Article> model) {
            this.model = model;
        }

        /**
         * Lazy loads data for data provider.
         *
         * @return A list of etymons.
         */
        @Override
        protected List<Etymon> getData() {
            return new EtymonService().getEtymonsOfArticle(model.getObject());
        }
    }

    /**
     * A data view for etymons.
     */
    private class EtymonDataView extends DataView<Etymon> {
        /**
         * Creates a data view for etymons.
         *
         * @param dataProvider a data provider
         */
        protected EtymonDataView(IDataProvider<Etymon> dataProvider) {
            super("etymonDataView", dataProvider);
            add(new RowSelectBehavior());
        }

        /**
         * Populates data view items.
         *
         * @param item a data view item
         */
        @Override
        protected void populateItem(Item<Etymon> item) {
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
         * An etymon model.
         */
        private final Etymon etymon;

        /**
         * Index in the list of etymons.
         */
        private final int index;

        /**
         * Creates a behavior.
         *
         * @param etymon an etymon object
         */
        public IndexChangeBehavior(Etymon etymon, int index) {
            super("change");
            this.etymon = etymon;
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
            EtymonService etymonService = new EtymonService();
            List<Etymon> articleEtymons = etymonService.getEtymonsOfArticle(model.getObject());

            try {
                int newIndex = Integer.parseInt(input);

                if (newIndex >= 0 && index != newIndex && newIndex < dataProvider.size()) {
                    articleEtymons.remove(etymon);
                    articleEtymons.add(newIndex, etymon);

                    etymonService.setEtymonsOfArticle(model.getObject().getId(), articleEtymons);
                }
            } catch (NumberFormatException ignored) {
            } finally {
                target.add(etymonDataViewContainer);
            }
        }
    }
}
