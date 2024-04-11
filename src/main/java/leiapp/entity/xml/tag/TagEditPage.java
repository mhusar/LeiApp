package leiapp.entity.xml.tag;

import leiapp.auth.WebSession;
import leiapp.entity.xml.document.Document;
import leiapp.ui.label.TitleLabel;
import leiapp.ui.page.BasePage;
import leiapp.ui.panel.FeedbackPanel;
import org.apache.wicket.Component;
import org.apache.wicket.MarkupContainer;
import org.apache.wicket.ajax.AjaxRequestTarget;
import org.apache.wicket.ajax.markup.html.AjaxLink;
import org.apache.wicket.authroles.authorization.strategies.role.annotations.AuthorizeInstantiation;
import org.apache.wicket.model.CompoundPropertyModel;
import org.apache.wicket.model.IModel;
import org.apache.wicket.model.Model;

import java.util.List;

/**
 * A page containing a tag list and a tag edit form.
 */
@AuthorizeInstantiation("SIGNED_IN")
public class TagEditPage extends BasePage {
    /**
     * Model of the edited tag object.
     */
    private final CompoundPropertyModel<Tag> model;

    /**
     * Parent document of tags.
     */
    private final IModel<Document> documentModel;

    /**
     * Creates a tag edit page.
     */
    public TagEditPage(IModel<Document> documentModel) {
        List<Tag> allTags = new TagService(documentModel.getObject()).getAll();
        this.documentModel = documentModel;

        if (allTags.isEmpty()) {
            Tag tag = new Tag();

            // set parent document
            tag.setDocument(documentModel.getObject());

            model = new CompoundPropertyModel<>(tag);
        } else {
            model = new CompoundPropertyModel<>(allTags.get(0));
        }
    }

    /**
     * Called when a tag edit page is initialized.
     */
    @Override
    protected void onInitialize() {
        super.onInitialize();
        MarkupContainer feedbackPanel = new FeedbackPanel();

        add(new TitleLabel(getString("TagEditPage.header")));
        add(feedbackPanel);
        add(new TagEditPanel(model, documentModel));
        add(new TagListViewPanel(model, documentModel));
        add(new AddTagButton());
    }

    /**
     * A button which starts the creation of a new tag.
     */
    private final class AddTagButton extends AjaxLink<Void> {
        /**
         * Creates an add tag button.
         */
        private AddTagButton() {
            super("addTagButton");
        }

        /**
         * Called on button click.
         *
         * @param target target that produces an Ajax response
         */
        @Override
        public void onClick(AjaxRequestTarget target) {
            MarkupContainer tagEditPage = findParent(TagEditPage.class);
            MarkupContainer tagListViewPanel = (TagListViewPanel) tagEditPage.get("tagListViewPanel");
            MarkupContainer feedbackPanel = (FeedbackPanel) tagEditPage.get("feedbackPanel");
            Component tagListView = new TagListViewPanel.TagListView(new Model<>(new Tag()), documentModel);
            MarkupContainer tagEditPanel = (TagEditPanel) tagEditPage.get("tagEditPanel");
            Tag tag = new Tag();

            // set parent document
            tag.setDocument(documentModel.getObject());

            Component tagEditForm = new TagEditForm(new CompoundPropertyModel<>(tag), documentModel);

            target.add(tagListViewPanel.addOrReplace(tagListView));
            target.add(tagEditPanel.addOrReplace(tagEditForm));
            target.focusComponent(tagEditForm.get("name"));
            WebSession.get().clearFeedbackMessages();
            target.add(feedbackPanel);
        }
    }
}
