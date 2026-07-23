package leiapp.entity.bibliography;

import leiapp.auth.UserRoles;
import leiapp.ui.panel.FeedbackPanel;
import org.apache.wicket.MarkupContainer;
import org.apache.wicket.ajax.AjaxRequestTarget;
import org.apache.wicket.ajax.markup.html.AjaxLink;
import org.apache.wicket.authroles.authorization.strategies.role.annotations.AuthorizeAction;
import org.apache.wicket.markup.ComponentTag;
import org.apache.wicket.markup.html.WebMarkupContainer;
import org.apache.wicket.markup.html.basic.Label;
import org.apache.wicket.markup.html.form.*;
import org.apache.wicket.markup.html.panel.Panel;
import org.apache.wicket.markup.repeater.Item;
import org.apache.wicket.markup.repeater.RefreshingView;
import org.apache.wicket.markup.repeater.util.ModelIteratorAdapter;
import org.apache.wicket.model.CompoundPropertyModel;
import org.apache.wicket.model.IModel;
import org.apache.wicket.model.Model;
import org.apache.wicket.model.PropertyModel;

import java.util.Iterator;

/**
 * A list view panel for bibliography data.
 */
@AuthorizeAction(action = "RENDER", roles = {UserRoles.ADMIN})
public class BibliographyDatumListViewPanel extends Panel {
    /**
     * Creates a list view panel for bibliography data.
     *
     * @param bibliographyModel model of a bibliography object
     */
    public BibliographyDatumListViewPanel(IModel<Bibliography> bibliographyModel) {
        super("bibliographyDatumListViewPanel", bibliographyModel);

        add(new BibliographyDatumListView());
        setOutputMarkupId(true);
    }

    /**
     * A list view for bibliography data.
     */
    public class BibliographyDatumListView extends RefreshingView<BibliographyDatum> {
        /**
         * Creates a tag list view.
         */
        public BibliographyDatumListView() {
            super("bibliographyDatumListView");
        }

        /**
         * Returns an iterator for item models.
         *
         * @return An iterator.
         */
        @Override
        protected Iterator<IModel<BibliographyDatum>> getItemModels() {
            Bibliography bibliography = (Bibliography) BibliographyDatumListViewPanel.this.getDefaultModelObject();
            Iterator<BibliographyDatum> iterator = bibliography.getBibliographyData().iterator();

            return new ModelIteratorAdapter<>(iterator) {
                @Override
                protected IModel<BibliographyDatum> model(BibliographyDatum bibliographyDatum) {
                    return Model.of(bibliographyDatum);
                }
            };
        }

        /**
         * Called on populate.
         *
         * @param item a list item
         */
        @Override
        protected void populateItem(Item<BibliographyDatum> item) {
            // populate item
            MarkupContainer itemContainer = new WebMarkupContainer("itemContainer");
            MarkupContainer header = new WebMarkupContainer("header");
            MarkupContainer bodyWrapper = new WebMarkupContainer("bodyWrapper");
            MarkupContainer body = new WebMarkupContainer("body");
            Button accordionButton = new Button("accordionButton") {
                @Override
                protected void onComponentTag(ComponentTag tag) {
                    super.onComponentTag(tag);
                    bodyWrapper.setOutputMarkupId(true);
                    tag.put("data-bs-target", "#" + bodyWrapper.getMarkupId());
                }
            };
            Label label = new Label("label", String.format("%s [%d]", item.getModelObject().getSourceSiglum(),
                    item.getModelObject().getId()));

            item.add(itemContainer);
            itemContainer.add(header);
            header.add(accordionButton);
            accordionButton.add(label);
            itemContainer.add(bodyWrapper);
            bodyWrapper.add(body);

            // populate form
            Form<BibliographyDatum> form = new Form<>("form");
            form.setDefaultModel(new CompoundPropertyModel<>(item.getModel()));

            FeedbackPanel feedbackPanel = new FeedbackPanel();
            TextField<String> sourceSiglumTaggedTextField = new TextField<>("sourceSiglumTagged");
            TextField<String> siglumLocationTextField = new TextField<>("siglumLocation");
            NumberTextField<Integer> startPageTextField = new NumberTextField<>("startPage");
            NumberTextField<Integer> endPageTextField = new NumberTextField<>("endPage");
            TextArea<String> notesTextArea = new TextArea<>("notes");
            TextArea<String> pageNumberInformationTextArea = new TextArea<>("pageNumberInformation");
            UrlTextField hyperlinkTextField = new UrlTextField("hyperlink", new PropertyModel<>(form.getDefaultModel(),
                    "hyperlink"));
            CheckBox pageNumberNeededCheckBox = new CheckBox("pageNumberNeeded");
            CheckBox siglumDatedCheckBox = new CheckBox("siglumDated");

            form.add(feedbackPanel);
            form.add(sourceSiglumTaggedTextField);
            form.add(siglumLocationTextField);
            form.add(startPageTextField);
            form.add(endPageTextField);
            form.add(notesTextArea);
            form.add(pageNumberInformationTextArea);
            form.add(hyperlinkTextField);
            form.add(pageNumberNeededCheckBox);
            form.add(siglumDatedCheckBox);
            form.add(new EditDatingMappingsButton(form));
            form.add(new EditAuthorsButton(form));
            form.add(new RemoveButton(item));
            body.add(form);
        }
    }

    /**
     * A button which remove a bibliography datum.
     */
    private class RemoveButton extends AjaxLink<Void> {
        /**
         * The parent item.
         */
        private final Item<BibliographyDatum> item;

        /**
         * Creates a button.
         *
         * @param item the parent list item
         */
        public RemoveButton(Item<BibliographyDatum> item) {
            super("removeButton");
            this.item = item;
            Bibliography bibliography = (Bibliography) BibliographyDatumListViewPanel.this.getDefaultModelObject();

            if (item.getIndex() == 0 && bibliography.getBibliographyData().size() == 1) {
                setEnabled(false);
            }
        }

        /**
         * Called on click.
         *
         * @param target target that produces an Ajax response
         */
        @Override
        public void onClick(AjaxRequestTarget target) {
            Bibliography bibliography = (Bibliography) BibliographyDatumListViewPanel.this.getDefaultModelObject();

            bibliography.getBibliographyData().remove(item.getModelObject());
            target.add(BibliographyDatumListViewPanel.this);
        }
    }

    /**
     * A button which opens a panel to edit authors.
     */
    private static class EditAuthorsButton extends AjaxLink<Void> {
        /**
         * The parent form.
         */
        private final Form<?> form;

        /**
         * Creates a button.
         *
         * @param form the parent form
         */
        public EditAuthorsButton(Form<?> form) {
            super("editAuthorsButton");
            this.form = form;
        }

        /**
         * Called on click.
         *
         * @param target target that produces an Ajax response
         */
        @Override
        @SuppressWarnings("unchecked")
        public void onClick(AjaxRequestTarget target) {
            IModel<BibliographyDatum> model = (IModel<BibliographyDatum>) form.getDefaultModel();
        }
    }

    /**
     * A button which opens a panel to edit dating mappings.
     */
    private class EditDatingMappingsButton extends AjaxLink<Void> {
        /**
         * The parent form.
         */
        private final Form<?> form;

        /**
         * Creates a button.
         *
         * @param form the parent form
         */
        public EditDatingMappingsButton(Form<?> form) {
            super("editDatingMappingsButton");
            this.form = form;
        }

        /**
         * Called on click.
         *
         * @param target target that produces an Ajax response
         */
        @Override
        @SuppressWarnings("unchecked")
        public void onClick(AjaxRequestTarget target) {
            IModel<Bibliography> bibliographyModel = (IModel<Bibliography>) BibliographyDatumListViewPanel.this
                    .getDefaultModel();
            IModel<BibliographyDatum> bibliographyDatumModel = (IModel<BibliographyDatum>) form.getDefaultModel();

            getPage().visitChildren(DatingMappingIndexPanel.class, (component, iVisit) -> {
                DatingMappingIndexPanel panel = (DatingMappingIndexPanel) component;
                panel.show(target, new CompoundPropertyModel<>(bibliographyDatumModel));
                panel.setBibliographyModel(bibliographyModel);
            });
        }
    }
}
