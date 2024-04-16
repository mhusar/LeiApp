package leiapp.entity.card;

import leiapp.entity.article.Article;
import leiapp.entity.atom.Atom;
import leiapp.entity.atom.AtomEditPanel;
import leiapp.entity.bibliography.composite.BibliographySearchPanel;
import leiapp.ui.iiif.IiifViewer;
import leiapp.ui.table.PagingNavigator;
import org.apache.wicket.ajax.AjaxRequestTarget;
import org.apache.wicket.ajax.markup.html.AjaxLink;
import org.apache.wicket.authorization.Action;
import org.apache.wicket.authroles.authorization.strategies.role.annotations.AuthorizeAction;
import org.apache.wicket.extensions.markup.html.repeater.data.table.NavigatorLabel;
import org.apache.wicket.extensions.markup.html.repeater.util.SortParam;
import org.apache.wicket.markup.ComponentTag;
import org.apache.wicket.markup.html.WebMarkupContainer;
import org.apache.wicket.markup.html.basic.Label;
import org.apache.wicket.markup.html.panel.Panel;
import org.apache.wicket.markup.repeater.Item;
import org.apache.wicket.markup.repeater.data.GridView;
import org.apache.wicket.model.CompoundPropertyModel;
import org.apache.wicket.model.IModel;

import java.util.ArrayList;
import java.util.List;

/**
 * A panel used to manage IIIF cards of an article.
 */
@AuthorizeAction(action = Action.RENDER, roles = {"SIGNED_IN"})
public class IiifCardMappingPanel extends Panel {
    /**
     * Creates a IIIF inventory panel.
     *
     * @param id    ID of the panel
     * @param model model of an article
     */
    public IiifCardMappingPanel(String id, IModel<Article> model) {
        super(id, model);
        List<SortParam<String>> sortParams = new ArrayList<>();
        sortParams.add(new SortParam<>("path", true));
        sortParams.add(new SortParam<>("number", true));

        IiifCardDataProviderForArticles dataProvider = new IiifCardDataProviderForArticles(model, sortParams);
        GridView<IiifCard> gridView = new GridView<>("cards", dataProvider) {
            /**
             * Populates items.
             *
             * @param item an item
             */
            @Override
            protected void populateItem(Item<IiifCard> item) {
                WebMarkupContainer navbar = new WebMarkupContainer("navbar") {
                    @Override
                    protected void onComponentTag(ComponentTag tag) {
                        super.onComponentTag(tag);
                        List<Atom> atoms = new CardService().getAtomsOfCard(item.getModelObject());

                        if (atoms.isEmpty()) {
                            tag.append("class", "bg-primary", " ");
                        } else {
                            tag.append("class", "bg-success", " ");
                        }
                    }
                };

                item.add(new IiifViewer("viewer", item.getModel()));
                navbar.add(new CreateAtomButton(item.getModel()));
                navbar.add(new DragToCardButton(item.getModel()));
                item.add(navbar);
            }

            /**
             * Populates empty items.
             *
             * @param item an item
             */
            @Override
            protected void populateEmptyItem(Item<IiifCard> item) {
                WebMarkupContainer navbar = new WebMarkupContainer("navbar");

                item.add(new Label("viewer"));
                navbar.add(new Label("createAtomButton"));
                navbar.add(new Label("dragToCardButton"));
                item.add(navbar.setVisible(false));
            }
        };
        WebMarkupContainer container = new WebMarkupContainer("container");
        AtomEditPanel atomEditPanel = new AtomEditPanel(gridView, container);
        BibliographySearchPanel bibliographySearchPanel = new BibliographySearchPanel(atomEditPanel);

        container.add(new NavigatorLabel("navigatorLabel", gridView));
        container.add(new PagingNavigator("pagingNavigator", gridView));
        gridView.setRows(4);
        gridView.setColumns(3);

        add(atomEditPanel);
        add(bibliographySearchPanel);
        add(container.setOutputMarkupId(true));
        add(gridView);
        setOutputMarkupId(true);
    }

    /**
     * A button creating an atom linked to a card.
     */
    private class CreateAtomButton extends AjaxLink<IiifCard> {
        /**
         * Creates a button.
         *
         * @param model card model
         */
        public CreateAtomButton(IModel<IiifCard> model) {
            super("createAtomButton", model);
        }

        /**
         * Called on click.
         *
         * @param target target that produces an Ajax response
         */
        @Override
        public void onClick(AjaxRequestTarget target) {
            Atom atom = new Atom();

            atom.setArticle((Article) IiifCardMappingPanel.this.getDefaultModelObject());
            atom.setCard((Card) getDefaultModelObject());

            CompoundPropertyModel<Atom> model = new CompoundPropertyModel<>(atom);
            AtomEditPanel atomEditPanel = (AtomEditPanel) IiifCardMappingPanel.this
                    .get("atomEditPanel");

            atomEditPanel.show(target, model);
        }
    }

    /**
     * A drag handle to drag cards onto cards.
     */
    private static class DragToCardButton extends WebMarkupContainer {
        /**
         * Creates a button
         *
         * @param model card model
         */
        public DragToCardButton(IModel<?> model) {
            super("dragToCardButton", model);
        }

        /**
         * Called on component tag.
         *
         * @param tag component tag
         */
        @Override
        protected void onComponentTag(ComponentTag tag) {
            super.onComponentTag(tag);
            IiifCard card = (IiifCard) getDefaultModelObject();

            tag.put("draggable", "true");
            tag.put("ondragstart", String.format("event.dataTransfer.setData('text/plain', '%s#%s')", card.getId(),
                    card.getClass().getSimpleName()));
            tag.put("onfocus", "this.blur()");
        }
    }
}
